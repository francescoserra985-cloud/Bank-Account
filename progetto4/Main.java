package progetto4;

public class Main {
	public static void main(String[] args) {
		ContoBancario conto = new ContoBancario("Francesco Serra", 500.0);
		
		conto.stampaSaldo();
		conto.preleva(100);
		conto.deposita(200);
		conto.stampaSaldo();
	}
}
