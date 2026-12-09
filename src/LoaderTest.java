import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;

import java.util.ArrayList;

/**
 * Testing for the knapsack (Loader) algorithm.
 */
public class LoaderTest{

  private Box box1 = new Box(1, 1, "1");
  private Box box2 = new Box(2, 2, "2");

  @Test
  public void testBox(){
    assertEquals(1, box1.getValue());
    assertEquals(1, box1.getVolume());
    assertEquals("1", box1.getId());
    Box testEqualsBox = new Box(1, 1, "1");
    assertEquals(box1, testEqualsBox);
    assertNotEquals(box1, box2);
  }

  @Test
  public void testLoaderConstructor(){
    ArrayList<Box> boxes = new ArrayList<>();
    boxes.add(box1);
    boxes.add(box2);
    Loader loader = new Loader(boxes, 100);
    boxes.get(0).setValue(100);
    ArrayList<Box> loaderBoxes = loader.getBoxes();
    assertNotEquals(boxes.get(0), loaderBoxes.get(0));
    assertEquals(boxes.get(1), loaderBoxes.get(1));
    assertEquals(100, loader.getCapacity());
  }
}