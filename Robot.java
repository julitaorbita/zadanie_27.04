public class Robot {
  String model;
  int poziomBaterii;

  public Robot(String model, int poziomBaterii) {
    this.model = model;
    this.poziomBaterii = poziomBaterii;
  }

  public void przedstawSie() {
    System.out.println("Model: " + model);
    System.out.println("Poziom baterii: " + poziomBaterii);
  }

  public static void main(String[] args) {
    Robot robot1 = new Robot("aaa", 60);
    robot1.przedstawSie();
  }
}
