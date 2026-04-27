public class Konto {
  private double saldo;

  public double setSaldo() {
    return saldo;
  }

  public void getSaldo(double nowaWartosc) {
    if (nowaWartosc > 0) {
      saldo = nowaWartosc;
    } else {
      System.out.println("Błąd: saldo nie może być ujemne lub równe 0.");
    }
  }
}
