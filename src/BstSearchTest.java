import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BstSearchTest {
        @Test
    void testContains_WhenValueExists() {
        /*
                10
               /  \
              5    15
        */
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(10);
        root.left = new BinaryTreeNode<>(5);
        root.right = new BinaryTreeNode<>(15);

        assertTrue(BstSearch.contains(root, 5));
        assertTrue(BstSearch.contains(root, 10));
        assertTrue(BstSearch.contains(root, 15));
    }

    @Test
    void testContains_WhenValueDoesNotExist() {
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(10);
        root.left = new BinaryTreeNode<>(5);
        root.right = new BinaryTreeNode<>(15);

        assertFalse(BstSearch.contains(root, 20));
        assertFalse(BstSearch.contains(root, 7));
    }

    @Test
    void testContains_OnEmptyTree() {
        assertFalse(BstSearch.contains(null, 10));
    }

    @Test
    void testContains_SingleNodeTree() {
        BinaryTreeNode<Integer> root = new BinaryTreeNode<>(42);

        assertTrue(BstSearch.contains(root, 42));
        assertFalse(BstSearch.contains(root, 100));
    }

    @Test
    void testContains_WithStrings() {
        /*
                "m"
               /   \
             "a"   "z"
        */
        BinaryTreeNode<String> root = new BinaryTreeNode<>("m");
        root.left = new BinaryTreeNode<>("a");
        root.right = new BinaryTreeNode<>("z");

        assertTrue(BstSearch.contains(root, "a"));
        assertFalse(BstSearch.contains(root, "x"));
    }
}
