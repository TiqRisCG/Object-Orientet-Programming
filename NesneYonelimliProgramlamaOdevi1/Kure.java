package NesneYonelimliProgramlamaOdevi1;

public class Kure extends UcBoyutlu {
	
	public double yaricap ;
	
	public Kure(double yaricap) {
		this.yaricap = yaricap;
	}
	
	public double kurealanhesapla() {
		return 4*Math.PI*yaricap*yaricap;
	}
	
	public double kurehacimhesapla() {
		return (4*Math.PI*yaricap*yaricap*yaricap)/3;
	}

}
