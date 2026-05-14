package sol;

import src.ITreeNode;
import src.Row;

/**
 * A class representing a leaf in the decision tree.
 */
public class DecisionLeaf implements ITreeNode {
    private String outcome;
    /**
     * Constructor for DecisionLeaf
     * @param outcome - outcome associated with leaf
     * */
    public DecisionLeaf(String outcome) {
        this.outcome = outcome;
    }

    /**
     * Returns outcome stored in leaf
     *
     * @param forDatum the datum to lookup a decision for
     * @return the decision tree's decision
     */
    public String getDecision(Row forDatum) {
        return this.outcome;
    }
}
