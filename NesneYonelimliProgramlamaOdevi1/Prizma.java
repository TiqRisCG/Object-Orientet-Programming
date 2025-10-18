package NesneYonelimliProgramlamaOdevi1;

public class Prizma extends UcBoyutlu {
	
	public double boy,en,yukseklik ;
	
	public Prizma(double boy, double en, double yukseklik) {
		this.boy = boy;
		this.en = en;
		this.yukseklik = yukseklik;
	}
	
	public double prizmaalanhesapla() {
		return (2*boy*en)+(2*boy*yukseklik)+(2*en*yukseklik);
	}
	
	public double prizmahacimhesapla() {
		return boy*en*yukseklik;
	}

}
