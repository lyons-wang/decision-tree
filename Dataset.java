package sol;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Random;

import src.AttributeSelection;
import src.IDataset;
import src.Row;

import javax.management.Attribute;

/**
 * A class representing a training dataset for the decision tree
 */
// TODO: Uncomment this once you've implemented the methods in the IDataset interface!
public class Dataset implements IDataset {
    private List<String> attributeList;
    private List<Row> dataObjects;
    private AttributeSelection selectionType;
    /**
     * Constructor for a Dataset object
     * @param attributeList - a list of attributes
     * @param dataObjects -  a list of rows
     * @param selectionType - an enum for which way to select attributes
     */
    public Dataset(List<String> attributeList, List<Row> dataObjects, AttributeSelection selectionType) {
        this.attributeList = attributeList;
        this.dataObjects = dataObjects;
        this.selectionType = selectionType;
    }

    /**
     * Gets list of attributes in the dataset
     *
     * @return a list of strings
     */
    public List<String> getAttributeList() {
        return this.attributeList;
    }

    /**
     * Gets list of data objects (row) in the dataset
     *
     * @return a list of Rows
     */
    public List<Row> getDataObjects() {
        return this.dataObjects;
    }

    /**
     * Returns the attribute selection type (alphabetical, reverse alphabetical, random) for this Dataset
     *
     * @return the attribute selection type
     */
    public AttributeSelection getSelectionType() {
        return this.selectionType;
    }

    /**
     * finds the size of the dataset (number of rows)
     *
     * @return the number of rows in the dataset
     */
    public int size() {
        return this.dataObjects.size();
    }

    /**
     * Produces a new attribute list with the target attribute removed
     *
     * @param targetAttribute - attribute to remove
     * @return list with all the attributes except the targetAttribute
     * */
    public void newAttributeList(String targetAttribute) {
        List<String> newAtList = this.removeAttribute(targetAttribute);
        this.attributeList = newAtList;
    }

    /**
     * Obtains all possible values from an inputted attribute
     * @param attribute - attribute to get all possible values from
     * @return list of all possible values
     * */
    public ArrayList<String> allValues(String attribute) {
        ArrayList<String> valueList = new ArrayList<>();
        for (Row row : this.dataObjects) {
            String val = row.getAttributeValue(attribute);
            if (!valueList.contains(val)) {
                valueList.add(val);
            }
        }
        return valueList;
    }

    /**
     * Creates a hashmap that maps every attribute onto all possible values
     * @return hashmap with mapped attributes and values
     * */
    private HashMap<String, List<String>> attributeToValues() {
        HashMap<String, List<String>> hashymap = new HashMap<>();
        for (String attribute : this.attributeList) {
           hashymap.put(attribute, this.allValues(attribute));
        }
        return hashymap;
    }

    /**
     * Returns a list of all rows whose inputted attribute maps to the same value
     * @param attribute - attribute whose values we are finding matching rows for
     * @return list of rows that all have the given attribute map to the same value
     * */
    private List<Row> isolateRows(String attribute, String value) {
        List<Row> rows = new ArrayList<>();
            for (Row row : this.dataObjects) {
                if (row.getAttributeValue(attribute).equals(value)) {
                    rows.add(row);
                }
            }
        return rows;
    }

    /**
     * Removes a specified attribute from the attribute list
     *
     * @param attribute - attribute to be removed
     * @return list of attributes without the inputted one
     * */
    private List<String> removeAttribute(String attribute) {
        List<String> newAttributeList = new ArrayList<>();
        for (String at : this.attributeList) {
            if (!at.equals(attribute)) {
                newAttributeList.add(at);
            }
        }
        return newAttributeList;
    }

    /**
     * Creates a hashmap of values to number of rows that contain it
     *
     * @param targetAttribute - attribute that we want to count the number of times each unique values is used in a row
     * @return hashmap of the value to number of rows that contain it
     * */
    private HashMap<String, Integer> hashyCount(String targetAttribute) {
        HashMap<String, Integer> hashymap = new HashMap<>();
        for (Row row : this.dataObjects) {
            String val = row.getAttributeValue(targetAttribute);
            if (!hashymap.containsKey(row.getAttributeValue(targetAttribute))) {
                hashymap.put(val, 1);
            } else {
                hashymap.put(val,
                        hashymap.get(val) + 1);
            }
        }
        return hashymap;
    }

    /**
     * Finds the most common value for an inputted attribute
     *
     * @param targetAttribute - attribute to find most common value for
     * @return most common value
     * */
    public String defaultFinder(String targetAttribute) {
        String maxKey = null;
        int counter = 0;
        HashMap<String, Integer> hashymap = this.hashyCount(targetAttribute);
        for (String key : hashymap.keySet()) {
            int valueCounter = hashymap.get(key);
            if (counter < valueCounter) {
                maxKey = key;
                counter = valueCounter;
            }
        }
        return maxKey;
    }

    /**
     * Gets list of edges that are the outgoingEdges of an AttributeNode
     *
     * @param attribute -
     * @param targetAttribute -
     * */
    public List<ValueEdge> makeEdges(String attribute, String targetAttribute) {
        List<ValueEdge> edges = new ArrayList<>();
        List<String> values = this.attributeToValues().get(attribute);
        for (String value : values) {
            Dataset newData = new Dataset(this.removeAttribute(attribute), this.isolateRows(attribute, value),
                    this.getSelectionType());
            TreeGenerator generator = new TreeGenerator();
            ValueEdge edge = new ValueEdge(generator.makeNode(newData, targetAttribute), value);
            edges.add(edge);
        }
        return edges;
    }

    /**
     * Gets attribute for a node to split its data on
     *
     * @return attribute to split on
     * */
    public String getAttributeToSplitOn() {
        if (this.selectionType == AttributeSelection.ASCENDING_ALPHABETICAL) {
            return this.attributeList.stream().sorted().toList().get(0);
        }
        if (this.selectionType == AttributeSelection.DESCENDING_ALPHABETICAL) {
            return this.attributeList.stream().sorted().toList().get(this.attributeList.size() - 1);
        }
        if (this.selectionType == AttributeSelection.RANDOM) {
            Random random = new Random();
            int upperBound = this.attributeList.size();
            int randomNum = random.nextInt(upperBound);
            return this.attributeList.get(randomNum);
        }

        throw new RuntimeException("Non-Exhaustive Selection Type");
    }
}