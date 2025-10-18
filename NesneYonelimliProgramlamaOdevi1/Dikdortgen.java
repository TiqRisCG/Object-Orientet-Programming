package NesneYonelimliProgramlamaOdevi1;

public class Dikdortgen extends IkiBoyutlu {
	
	public double uzunluk, genislik ;
	
	public Dikdortgen(double uzunluk, double genislik) {
		this.uzunluk = uzunluk;
		this.genislik = genislik;
	}

	public double dikdortgenhesapla() {
		return uzunluk*genislik;
	}

}
