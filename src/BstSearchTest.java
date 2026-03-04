import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BstSearchTest {
    @Test
    public void testContains() {
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(5);
        root.left = new BinaryTreeNode<>(3);
        root.right = new BinaryTreeNode<>(7);
        root.left.left = new BinaryTreeNode<>(2);
        root.left.right = new BinaryTreeNode<>(4);
        root.right.left = new BinaryTreeNode<>(6);
        root.right.right = new BinaryTreeNode<>(8);

        assertTrue(BstSearch.contains(root, 5));
        assertTrue(BstSearch.contains(root, 3));

        assertFalse(BstSearch.contains(root, 9));
        assertFalse(BstSearch.contains(root, 1));
    }

    @Test
    public void testContainsNullTarget() {
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(5);
        assertThrows(NullPointerException.class, () -> BstSearch.contains(root, null));
    }

    @Test
    public void testContainsEmptyTree() {
        assertFalse(BstSearch.contains(null, 5));
    }
}
