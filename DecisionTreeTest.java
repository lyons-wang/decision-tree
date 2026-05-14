package sol;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import static org.junit.Assert.assertFalse;

import org.junit.Assert;
import org.junit.Test;
import org.junit.Before;
import src.AttributeSelection;
import src.DecisionTreeCSVParser;
import src.Row;

import java.util.ArrayList;
import java.util.List;

/**
 * A class containing the tests for methods in the TreeGenerator and Dataset classes
 */
public class DecisionTreeTest {
    //TODO: Write more unit and system tests! Some basic guidelines that we will be looking for:
    // 1. Small unit tests on the Dataset class testing the IDataset methods
    // 2. Small unit tests on the TreeGenerator class that test the ITreeGenerator methods
    // 3. Tests on your own small dataset (expect 70% accuracy on testing data, 95% on training data)
    // 4. Test on the villains dataset (expect 70% accuracy on testing data, 95% on training data)
    // 5. Tests on the mushrooms dataset (expect 70% accuracy on testing data, 95% on training data)
    // Feel free to write more unit tests for your own helper methods -- more details can be found in the handout!

    /**
     * This test shows syntax for a basic assertEquals assertion -- can be deleted
     */
    @Test
    public void testAssertEqual() {
        assertEquals(2, 1 + 1);
    }

    /**
     * This test shows syntax for a basic assertTrue assertion -- can be deleted
     */
    @Test
    public void testAssertTrue() {
        assertTrue(true);
    }

    /**
     * This test shows syntax for a basic assertFalse assertion -- can be deleted
     */
    @Test
    public void testAssertFalse() {
        assertFalse(false);
    }

    String trainingPath = "data/animals.csv"; // TODO: replace with your own input file
    String targetAttribute = "Outcome"; // TODO: replace with your own target attribute
    TreeGenerator testGenerator;

    String trainingPath2 = "data/sweet-or-savory.csv";
    String targetAttribute2 = "Outcome";
    TreeGenerator test2Generator;

    String trainingPath3 = "data/weather.csv";
    String targetAttribute3 = "Outcome";
    TreeGenerator test3Generator;

    /**
     * Constructs the decision tree for testing based on the input file and the target attribute.
     */

    Dataset training;
    Dataset training2;
    Dataset training3;

    @Before
    public void buildTreeForTest() {
        List<Row> dataObjects = DecisionTreeCSVParser.parse(this.trainingPath);
        List<String> attributeList = new ArrayList<>(dataObjects.get(0).getAttributes());
        this.training = new Dataset(attributeList, dataObjects, AttributeSelection.ASCENDING_ALPHABETICAL);
        // builds a TreeGenerator object and generates a tree for "foodType"
        this.testGenerator = new TreeGenerator();
        this.testGenerator.generateTree(this.training, this.targetAttribute);

        List<Row> dataObjects2 = DecisionTreeCSVParser.parse(this.trainingPath2);
        List<String> attributeList2 = new ArrayList<>(dataObjects2.get(0).getAttributes());
        this.training2 = new Dataset(attributeList2, dataObjects2, AttributeSelection.DESCENDING_ALPHABETICAL);
        this.test2Generator = new TreeGenerator();
        this.test2Generator.generateTree(this.training2, this.targetAttribute2);

        List<Row> dataObjects3 = DecisionTreeCSVParser.parse(this.trainingPath3);
        List<String> attributeList3 = new ArrayList<>(dataObjects3.get(0).getAttributes());
        this.training3 = new Dataset(attributeList3, dataObjects3, AttributeSelection.ASCENDING_ALPHABETICAL);
        this.test3Generator = new TreeGenerator();
        this.test3Generator.generateTree(this.training3, this.targetAttribute3);
    }

    /**
     * Tests the expected classification of the "tangerine" row is a fruit
     */
    @Test
    public void testClassification() {
        // makes a new (partial) Row representing the tangerine from the example
        // TODO: make your own rows based on your dataset
        Row hamster = new Row("test row (hamster)");
        hamster.setAttributeValue("Name", "Hamster");
        hamster.setAttributeValue("Size", "Small");
        hamster.setAttributeValue("Diet", "Herbivore");
        hamster.setAttributeValue("Likes to be outside", "No");
        // TODO: make your own assertions based on the expected classifications
        // TODO: Uncomment this once you've implemented getDecision
        Assert.assertEquals("Domestic", this.testGenerator.getDecision(hamster));

        Row burger = new Row("test row (burger)");
        burger.setAttributeValue("High in Sugar", "No");
        burger.setAttributeValue("Has Umami", "No");
        burger.setAttributeValue("Protein", "High");
        Assert.assertEquals("Savory", this.test2Generator.getDecision(burger));

        Row matcha = new Row("test row (matcha)");
        matcha.setAttributeValue("High in Sugar", "Sometimes");
        matcha.setAttributeValue("Has Umami", "Yes");
        matcha.setAttributeValue("Protein", "Low");
        Assert.assertEquals("Sweet", this.test2Generator.getDecision(matcha));

        Row weather1 = new Row("test row (weather1)");
        weather1.setAttributeValue("Windy", "No");
        weather1.setAttributeValue("Rainy", "Yes");
        weather1.setAttributeValue("Sunny", "Yes");
        weather1.setAttributeValue("Snowing", "No");
        Assert.assertEquals("Bad", this.test3Generator.getDecision(weather1));
    }

    @Test
    public void testBasicDataset() {
        List<Row> dataObjects = DecisionTreeCSVParser.parse(this.trainingPath);
        List<String> attributeList = new ArrayList<>(dataObjects.get(0).getAttributes());
        Dataset testData = new Dataset(attributeList, dataObjects, AttributeSelection.ASCENDING_ALPHABETICAL);
        Assert.assertEquals(testData.size(), 6);
    }

    @Test
    public void testnewAttributeList() {
        this.training.newAttributeList("Outcome");
        List<String> list = new ArrayList<>();
        list.add("Likes to be outside");
        list.add("Diet");
        list.add("Size");
        Assert.assertEquals(this.training.getAttributeList(), list);
    }

    @Test
    public void testAllValues() {
        List<String> list = new ArrayList<>();
        list.add("Carnivore");
        list.add("Herbivore");
        list.add("Omnivore");
        Assert.assertEquals(this.training.allValues("Diet"), list);
    }

    @Test
    public void testDefaultFinder() {
        Assert.assertEquals(this.training2.defaultFinder("Outcome"), "Sweet");
    }

    @Test
    public void testValueEquals() {
        ValueEdge edge = new ValueEdge(new DecisionLeaf("fruit"), "true");
        Assert.assertEquals(edge.valueEquals("true"), true);
        Assert.assertEquals(edge.valueEquals("false"), false);
    }
}
