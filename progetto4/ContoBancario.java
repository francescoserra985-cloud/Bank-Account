package progetto4;

public class ContoBancario {
	private String titolare;
	private double saldo;
	
	public ContoBancario(String titolare, double saldoIniziale) {
		this.titolare = titolare;
		this.saldo = saldoIniziale;
	}
	
	public void deposita(double importo) {
		if(importo <= 0) {
			System.out.println("Importo non valido.");
			return;
		}
		saldo += importo;
		System.out.println("Depositati " + importo + " €");
	}
	
	public void preleva(double importo) {
		if (importo <= 0) {
			System.out.println("Importo non valido.");
		}else if (importo > saldo) {
			System.out.println("Saldo insufficente.");
		}else {
			saldo -= importo;
			System.out.println("Prelevati " + importo + " €");
		}
	}
	
	public void stampaSaldo() {
		System.out.println("Titolare conto: " + titolare + " - Saldo: " + saldo + " €");
	}
}
