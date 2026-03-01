import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BstSearchTest {
    private BinaryTreeNode<Integer> createIntTree() {
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(8);
        root.left = new BinaryTreeNode<>(3);
        root.right = new BinaryTreeNode<>(10);
        root.left.left = new BinaryTreeNode<>(1);
        root.left.right = new BinaryTreeNode<>(6);
        root.right.right = new BinaryTreeNode<>(14);
        return root;
    }
    
    @Test
    public void containsReturnsFalseWhenValueMissing() {
        BinaryTreeNode<Integer> root = createIntTree();
        assertFalse(BstSearch.contains(root, 7));
    }

    @Test
    public void containsThrowsForNullTarget() {
        BinaryTreeNode<Integer> root = createIntTree();
        assertThrows(NullPointerException.class, () -> BstSearch.contains(root, null));
    }

    @Test
    public void containsWorksWithStringType() {
        BinaryTreeNode<String> root = new BinaryTreeNode<>("m");
        root.left = new BinaryTreeNode<>("c");
        root.right = new BinaryTreeNode<>("t");
        root.left.right = new BinaryTreeNode<>("h");

        assertTrue(BstSearch.contains(root, "h"));
        assertFalse(BstSearch.contains(root, "z"));
    }
}
