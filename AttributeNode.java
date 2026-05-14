package sol;

import java.util.List;
import src.ITreeNode;
import src.Row;

/**
 * A class representing an inner node in the decision tree.
 */
public class AttributeNode implements ITreeNode {
    private List<ValueEdge> outgoingEdges;
    private String attribute;
    private String defaultValue;
    /**
     * Constructor for AttributeNode
     * @param outgoingEdges - all edges that come out from node
     * @param attribute - attribute node is being split on
     * @param defaultValue - default value
     * */
    public AttributeNode(List<ValueEdge> outgoingEdges, String attribute, String defaultValue) {
        this.outgoingEdges = outgoingEdges;
        this.attribute = attribute;
        this.defaultValue = defaultValue;
    }

    /**
     * Recursively traverses decision tree to return tree's decision for a row.
     *
     * @param forDatum - the datum to lookup a decision for
     * @return the decision tree's decision
     */
    public String getDecision(Row forDatum) {
        for (ValueEdge edge : this.outgoingEdges) {
            if (edge.valueEquals(forDatum.getAttributeValue(this.attribute))) {
             return edge.getChild().getDecision(forDatum);
            }
        }
        return this.defaultValue;
    }
}
