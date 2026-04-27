class Zwierze {
  void wydajDzwiek() {
    System.out.println("Dziwiek zwierzecia");
  }
}

class Kot extends Zwierze {
  @Override
  void wydajDzwiek() {
    System.out.println("Miau");
  }
}
