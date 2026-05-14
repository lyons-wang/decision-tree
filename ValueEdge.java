package sol;

import src.ITreeNode;
import src.Row;

import java.util.List;

/**
 * A class that represents the edge of an attribute node in the decision tree
 */
public class ValueEdge {
    private ITreeNode child;
    private String value;
    /**
     * Constructor for ValueEdge
     * @param child - node that the value edge leads to
     * @param value - value that leads to this value edge
     * */
    public ValueEdge(ITreeNode child, String value) {
        this.child = child;
        this.value = value;
    }

    /**
     * Checks if inputted value is equal to the value of this ValueEdge
     *
     * @param value - value we're checking if it is equal to the ValueEdge's
     * @return true if they are equal and false if not
     * */
    public boolean valueEquals(String value) {
        return this.value.equals(value);
    }

    /**
     * Gets child field of ValueEdge
     *
     * @return ValueEdge's child
     * */
    public ITreeNode getChild() {
        return this.child;
    }
}
