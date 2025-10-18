package NesneYonelimliProgramlamaOdevi1;

import java.util.Scanner;
public class NesneYonelimiProglamlamaTest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int sayi;

        do {//Menü
            System.out.println("Aşağıdaki seçeneklerden birini (1 - 5) seçiniz:");
            System.out.println("1. İçi dolu kare");
            System.out.println("2. Küp");
            System.out.println("3. İçi dolu eşkenar dik üçgen");
            System.out.println("4. eşkener dik üçgenprizma");
            System.out.println("5. Çıkış");
            sayi = scanner.nextInt();

            
            if (sayi < 1 || sayi > 5) {
                System.out.println("1 - 5 arasında bir tercih yapmalısınız.");
            } else if (sayi != 5) {
                System.out.print("Şekil için sayiyi giriniz: ");
                int size = scanner.nextInt();

                
                switch (sayi) {
                case 1:
                	 içidolukare(size);
                    break;
                case 2:
                	küp(size);
                    break;
                case 3:
                	 içidoluüçgen(size);
                    break;
                case 4:
                	üçgenprizma(size);
                    break;
            }
            }
        } while (sayi != 5);

        System.out.println("Programdan Çıktınız Tekrar Denemek İçin Yeniden Başlatın.");
        scanner.close();
    }

   
    public static void içidolukare(int size) {
    	
    	int alan = size * size ;//Alan hesabı için
    	System.out.println("Karenin Alanı: "+alan);//Ekrana yazdır.
    	
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print("* ");
            }
           
            System.out.println();
           
        }
      
    }
   
   
    public static void küp(int size) {
    	
    	int alan = size * size *6 ;//Alan hesabı için
    	System.out.println("Küp Alan: " +alan);//Ekrana yazdır.
    	
    	int hacim = size * size * size;//Hacim hesabı için
    	System.out.println("Küp Hacmi: " +hacim);//Ekrana yazdır.
    	
        for (int z = 0; z < size; z++) {
            for (int j = 0; j < size; j++) {
            	for(int i=0;i <size; i++) {
                if (i == 0 || i == size - 1 || j == 0 || j == size - 1) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();//Satır için
        }
        System.out.println();//Sutun için
    }
        }

  
    public static void içidoluüçgen(float size) {
    	
    	float alan = (size * size) / 2 ;//Alan hesabı için
    	System.out.println("Üçgenin Alanı: "+alan);//Ekrana yazdır.
    	
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

   
    public static void üçgenprizma(float size) {
    	
    	float alan = (size * size * 3) + (size * size) ;//Alan hesabı için
    	System.out.println("Üçgen prizmanın Alan: "+alan);//Ekrana yazdır.
    	
    	float hacim = (size * size / 2) * size;//Hacim hesabı için
    	System.out.println("Üçgen prizmanın Hacmi: "+hacim);//Ekrana yazdır.
    	
    	 for (int z = 0; z < size; z++) {
        for (int i = 1; i <= size; i++) {
            for (int j = 1; j <= i; j++) {
                if (i == size || j == 1 || j == i) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();//Satır için
        }
        System.out.println();//Sutun için
    }
}
}
