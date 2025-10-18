package NesneYonelimliProgramlamaOdevi1;

public class Daire extends IkiBoyutlu {
	
	public double yaricap ;
	
	public Daire(double yaricap) {
		this.yaricap = yaricap;
		
	}
	
	public double dairehesapla() {
		return Math.PI*yaricap*yaricap;
	}

}
