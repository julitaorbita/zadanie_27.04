class Paliwo {
  String typ = "Benzyna";
}

class Silnik extends Paliwo {
  void zatankuj(Paliwo p) {
    System.out.println("Tankowanie typu " + typ);
  }
}

public class Main {
  public static void main(String[] args) {
    Silnik s = new Silnik();
    Paliwo bak = new Paliwo();
    s.zatankuj(bak);
  }
}
