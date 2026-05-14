package sol;

import src.ITreeGenerator;
import src.ITreeNode;
import src.Row;

import java.util.ArrayList;
import java.util.List;

/**
 * A class that implements the ITreeGenerator interface used to generate a decision tree
 */
public class TreeGenerator implements ITreeGenerator<Dataset> {
    private ITreeNode root;
    /**
     * Constructor for TreeGenerator
     * */
    public TreeGenerator() {
        this.root = null;
    }

    /**
     * Creates an AttributeNode or DecisionLeaf based on given dataset and target attribute
     *
     * @param dataset - data to make a node from
     * @param targetAttribute - the attribute we want to get a decision for
     * @return node/leaf that comes from the given data to make a decision on the target attribute
     * */
    public ITreeNode makeNode(Dataset dataset, String targetAttribute) {
        if (dataset.getAttributeList().size() == 0) {
            return new DecisionLeaf(dataset.defaultFinder(targetAttribute));
        } else {
            String attribute = dataset.getAttributeToSplitOn();
            String defaultVal = dataset.defaultFinder(targetAttribute);
            return new AttributeNode(dataset.makeEdges(attribute, targetAttribute), attribute, defaultVal);
        }
    }

    /**
     * Generates the decision tree for a given training dataset.
     *
     * @param trainingData    the dataset to train on
     * @param targetAttribute the attribute to predict
     */
    public void generateTree(Dataset trainingData, String targetAttribute) {
        trainingData.newAttributeList(targetAttribute);
        this.root = this.makeNode(trainingData, targetAttribute);
    }

    /**
     * Looks up the decision for a datum in the decision tree.
     *
     * @param datum the datum to lookup a decision for
     * @return the decision of the row
     */
    public String getDecision(Row datum) {
        return this.root.getDecision(datum);
    }

}