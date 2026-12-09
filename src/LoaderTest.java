import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;

/**
 * Testing for the knapsack (Loader) algorithm.
 */
public class LoaderTest {

  private Box box1 = new Box(1, 1, "1");
  private Box box2 = new Box(2, 2, "2");
  private Box box3 = new Box(5, 4, "3");
  private Box box4 = new Box(10, 20, "4");
  private Box box5 = new Box(1, 5, "5");
  private Box box6 = new Box(15, 3, "6");

  @Test
  public void testBox() {
    assertEquals(1, box1.getValue());
    assertEquals(1, box1.getVolume());
    assertEquals("1", box1.getId());
    Box testEqualsBox = new Box(1, 1, "1");
    assertEquals(box1, testEqualsBox);
    assertNotEquals(box1, box2);
  }

  @Test
  public void testLoaderConstructor() {
    ArrayList<Box> boxes = new ArrayList<>();
    boxes.add(box1); // [1, 1, "1"]
    boxes.add(box2); // [2, 2, "2"]
    Loader loader = new Loader(boxes, 10);
    boxes.get(0).setValue(100);
    ArrayList<Box> loaderBoxes = loader.getBoxes();
    assertNotEquals(boxes.get(0), loaderBoxes.get(0));
    assertEquals(boxes.get(1), loaderBoxes.get(1));
    assertEquals(10, loader.getCapacity());
    assertEquals(-1, loader.getSubMatrix()[2][10]);
  }

  @Test
  public void testLoad() {
    ArrayList<Box> boxes = new ArrayList<>();
    boxes.add(box1); // [1, 1, "1"]
    boxes.add(box2); // [2, 2, "2"]
    boxes.add(box3); // [5, 4, "3"]
    boxes.add(box4); // [10, 20, "4"]
    boxes.add(box5); // [1, 5, "5"]
    boxes.add(box6); // [15, 3, "6"]
    // Max amount of value (profit) should be 23 (10 cap)
    Loader loader = new Loader(boxes, 10);
    int solution = loader.load(boxes.size(), loader.getCapacity());
    assertEquals(23, solution);
    loader = new Loader(boxes, 100);
    // Trivial solution, the max value should be all the values added (34 max value)
    solution = loader.load(boxes.size(), loader.getCapacity());
    assertEquals(34, solution);
  }
}