import java.util.ArrayList;

/**
 * This class solves the dynamic programming knapsack problem where
 * you have a limited amount of weight (in this version it's space
 * (volume) as the limit). The goal is to put as much value into the
 * sack (which will be a truck or some other vehicle) while not going
 * over the limited amount of space. Boxes will come in as an
 * ArrayList of Boxes (ArrayList<Box>).
 */
public class Loader{

  private ArrayList<Box> boxes = new ArrayList<>();
  private int capacity;

  /**
   * Constructor that creates a deep copy of the ArrayList.
   */
  public Loader(ArrayList<Box> boxes, int capacity){
    this.capacity = capacity;
    Box newBox;
    for (Box box : boxes){
      newBox = new Box(box.getValue(), box.getVolume(), box.getId());
      this.boxes.add(newBox);
    }
  }

  public ArrayList<Box> getBoxes(){
    return boxes;
  }

  public int getCapacity(){
    return capacity;
  }
}