import java.util.ArrayList;

/**
 * This class solves the dynamic programming knapsack problem where
 * you have a limited amount of weight (in this version it's space
 * (volume) as the limit). The goal is to put as much value into the
 * sack (which will be a truck or some other vehicle) while not going
 * over the limited amount of space. Boxes will come in as an
 * ArrayList of Boxes (ArrayList<Box>).
 */
public class Loader {

  private ArrayList<Box> boxes = new ArrayList<>();
  private int capacity; // capacity of volume
  private int[][] subMatrix; // matrix of subproblem solutions

  /**
   * Constructor that creates a deep copy of the ArrayList and sets up the matrix
   * of subproblem solutions.
   */
  public Loader(ArrayList<Box> boxes, int capacity) {
    this.capacity = capacity;
    Box newBox;
    for (Box box : boxes) {
      newBox = new Box(box.getValue(), box.getVolume(), box.getId()); // creating a new Box object for copying
      this.boxes.add(newBox);
    }
    subMatrix = new int[boxes.size() + 1][capacity + 1]; // creating the matrix of appropriate size
    for (int i = 0; i < boxes.size() + 1; i++){ // Setting values of the matrix
      for (int j = 0; j < capacity + 1; j++){
        subMatrix[i][j] = -1; // -1 means a cell hasn't been "answered" yet
      }
    }
  }

  /**
   *
   * @param n number of boxes left to check
   * @param remCapacity the remaining capacity
   */
  public int load(int n, int remCapacity) {
    if (n ==  0 || capacity == 0) { // base case
      return 0; // if we have no more boxes to look at or no more room we can't do anything (so return 0)
    }

    if (subMatrix[n][remCapacity] != -1) {
      return subMatrix[n][remCapacity]; // if the value has already been calculated just return it
    }

    Box curBox = boxes.get(n - 1); // the current box being looked at
    if (curBox.getVolume() <= remCapacity) { // the item "fits"
      int takeItem = load(n - 1, remCapacity - curBox.getVolume()) + curBox.getValue(); // choice of taking the item
      int dontTakeItem = load(n - 1, remCapacity); // choice of not taking the item
      subMatrix[n][remCapacity] = Math.max(takeItem, dontTakeItem); // want to maximize value (combinator)
      return subMatrix[n][remCapacity];
    }

    // The last case is that the item hasn't been looked at yet, doesn't fit, and isn't a base case
    // since it doesn't fit we have to "skip" it (go to the next thing, n - 1)
    subMatrix[n][remCapacity] = load(n - 1, remCapacity);
    return subMatrix[n][remCapacity];
  }

  public ArrayList<Box> getBoxes() {
    return boxes;
  }

  public int getCapacity() {
    return capacity;
  }

  public int[][] getSubMatrix() {
    return subMatrix;
  }
}