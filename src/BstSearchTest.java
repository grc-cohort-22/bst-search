import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class BstSearchTest {
  private BinaryTreeNode<Integer> createSampleTree() {
        return new BinaryTreeNode<>(10,
            new BinaryTreeNode<>(5,
                new BinaryTreeNode<>(3),
                new BinaryTreeNode<>(7)
            ),
            new BinaryTreeNode<>(15,
                null,
                new BinaryTreeNode<>(20)
            )
        );
    }

    @Test
    public void testEmptyTree() {
        assertFalse(BstSearch.contains(null, 10));
    }

    @Test
    public void testFindRoot() {
        BinaryTreeNode<Integer> root = createSampleTree();
        assertTrue(BstSearch.contains(root, 10));
    }

    @Test
    public void testFindLeftSubtree() {
        BinaryTreeNode<Integer> root = createSampleTree();
        assertTrue(BstSearch.contains(root, 3));
        assertTrue(BstSearch.contains(root, 7));
    }

    @Test
    public void testFindRightSubtree() {
        BinaryTreeNode<Integer> root = createSampleTree();
        assertTrue(BstSearch.contains(root, 15));
        assertTrue(BstSearch.contains(root, 20));
    }

    @Test
    public void testNotFound() {
        BinaryTreeNode<Integer> root = createSampleTree();
        assertFalse(BstSearch.contains(root, 999));
    }

    @Test
    public void testNullTargetThrowsException() {
        BinaryTreeNode<Integer> root = createSampleTree();

        assertThrows(NullPointerException.class, () -> {
            BstSearch.contains(root, null);
        });
    }
}
