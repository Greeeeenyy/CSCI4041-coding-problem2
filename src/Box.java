/**
 * Each item will be a Box object for the given knapsack problem. Each
 * box will have a monetary value (the net profit for delivering the box),
 * a space (volume) that it takes up (usually weight in the knapsack problem,
 * and an ID to determine which box is which if they somehow have the same
 * value and space.
 */
public class Box {

  private int value;
  private int volume;
  private String id;

  public Box(int value, int volume, String id) {
    this.value = value;
    this.volume = volume;
    this.id = id;
  }

  public int getValue() {
    return value;
  }
  public int getVolume() {
    return volume;
  }
  public String getId() {
    return id;
  }

  public void setValue(int value) {
    this.value = value;
  }

  public void setVolume(int volume) {
    this.volume = volume;
  }

  public void setId(String id) {
    this.id = id;
  }

  /**
   * Overriding equals method for testing.
   */
  @Override
  public boolean equals(Object box) {
    if (box instanceof Box) {
      Box equalsBox =  (Box) box; // Turning the Object into a Box
      return equalsBox.value == this.value && equalsBox.volume == this.volume && equalsBox.id == this.id;
    }
    return false;
  }
}