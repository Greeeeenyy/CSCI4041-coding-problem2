import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Testing for the knapsack (Loader) algorithm.
 */
public class LoaderTest{

  @Test
  public void testBox(){
    Box box = new Box(1, 1, "1");
    assertEquals(1, box.getValue());
    assertEquals(1, box.getVolume());
    assertEquals("1", box.getId());
    Box testEqualsBox = new Box(1, 1, "1");
    assertEquals(box, testEqualsBox);
  }
}