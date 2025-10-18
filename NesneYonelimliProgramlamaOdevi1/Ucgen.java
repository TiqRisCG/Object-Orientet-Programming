package NesneYonelimliProgramlamaOdevi1;

public class Ucgen extends IkiBoyutlu {
	
	public double yukseklik, tabanUzunlugu ;
	
	public Ucgen(double yukseklik, double tabanUzunlugu) {
		this.yukseklik = yukseklik;
		this.tabanUzunlugu = tabanUzunlugu;
	}
	
	public double ucgenhesapla() {
		return (yukseklik*tabanUzunlugu)/2;
	}
}
