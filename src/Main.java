public class Main {
    public static void main(String[] args) {
        // 1. OGRENCI BILGILERI VE NOT DEGISKENLERI
        String ogrenciAdi = "Berkay Koculu";
        String dersAdi = "Algoritma ve Programlama";

        int vizeNotu = 65;
        int finalNotu = 75;

        // 2. HESAPLAMA (Vize %40 + Final %60)
        double ortalama = (vizeNotu * 0.40) + (finalNotu * 0.60);

        // 3. GECME / KALMA MANTIKSAL KONTROLU (Boolean)
        // Ortalamanin 50'den buyuk/esit OLMASI VE Final notunun 50'den buyuk/esit OLMASI gerekir.
        boolean gectiMi = (ortalama >= 40) && (finalNotu >= 50);

        // 4. HARF NOTU HESAPLAMA (If / Else If / Else)
        String harfNotu;

        if (ortalama >= 90) {
            harfNotu = "AA";
        } else if (ortalama >= 80) {
            harfNotu = "BA";
        } else if (ortalama >= 70) {
            harfNotu = "BB";
        } else if (ortalama >= 60) {
            harfNotu = "CB";
        } else if (ortalama >= 50) {
            harfNotu = "CC";
        } else {
            harfNotu = "FF";
        }

        // 5. SONUCLARI KONSOLA YAZDIRMA
        System.out.println("==========================================");
        System.out.println("        OGRENCI NOT BILGI SISTEMI        ");
        System.out.println("==========================================");
        System.out.println("Ogrenci: " + ogrenciAdi);
        System.out.println("Ders:    " + dersAdi);
        System.out.println("------------------------------------------");
        System.out.println("Vize Notu:  " + vizeNotu);
        System.out.println("Final Notu: " + finalNotu);
        System.out.println("Ortalama:   " + ortalama);
        System.out.println("Harf Notu:  " + harfNotu);
        System.out.println("------------------------------------------");

        if (gectiMi) {
            System.out.println("DERS DURUMUTEBRIKLER, DERSİ GECETINIZ! 🎉");
        } else {
            System.out.println("DERS DURUMU: MAALESEF KALDINIZ (KALMA SEBEBI: Not yetersiz veya Final < 50) ");
        }
        System.out.println("==========================================");

        //bu dal branch kontrolü için eklendi
        //bu satır git stash için
        //denemee
    }
}