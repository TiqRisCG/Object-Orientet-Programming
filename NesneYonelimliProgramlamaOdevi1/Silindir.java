package NesneYonelimliProgramlamaOdevi1;

public class Silindir extends UcBoyutlu{
	
	public double yukseklik,yaricap ;
	
	public Silindir(double yukseklik, double yaricap) {
		this.yukseklik = yukseklik;
		this.yaricap = yaricap;
	}
	
	public double silindiralanhesapla() {
		return 2*Math.PI*yaricap*yukseklik;
	}
	
	public double silindirhacimhesapla() {
		return Math.PI*yaricap*yaricap*yukseklik;
	}

}
