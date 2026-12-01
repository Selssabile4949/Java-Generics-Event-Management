import java.util.ArrayList;

class KayitListesi<T> {
    private final String listeAdi;
    private final ArrayList<T> kayitlar;

    public KayitListesi(String listeAdi) {
        this.listeAdi = listeAdi;
        this.kayitlar = new ArrayList<>();
    }

    public void ekle(T kayit) {
        kayitlar.add(kayit);
    }

    public void yazdir() {
        System.out.println(listeAdi);
        for (T kayit : kayitlar) {
            System.out.println(kayit);
        }
    }

    public ArrayList<T> getKayitlar() {
        return kayitlar;
    }

    public String getListeAdi() {
        return listeAdi;
    }
}

class EtkinlikUtils {
    public static void herhangiListeyiYazdir(KayitListesi<?> liste) {
        liste.yazdir();
    }

    public static double sayilariTopla(KayitListesi<? extends Number> liste) {
        double toplam = 0;
        for (Number n : liste.getKayitlar()) {
            toplam += n.doubleValue();
        }
        return toplam;
    }
}

public class Main {
    public static void main(String[] args) {
        KayitListesi<String> katilimciListesi = new KayitListesi<>("Katılımcı Listesi");
        katilimciListesi.ekle("Ahmet Yılmaz");
        katilimciListesi.ekle("Ayşe Demir");
        katilimciListesi.ekle("Mehmet Kaya");

        KayitListesi<Double> biletFiyatListesi = new KayitListesi<>("Bilet Fiyat Listesi");
        biletFiyatListesi.ekle(150.0);
        biletFiyatListesi.ekle(200.0);
        biletFiyatListesi.ekle(175.5);

        EtkinlikUtils.herhangiListeyiYazdir(katilimciListesi);
        EtkinlikUtils.herhangiListeyiYazdir(biletFiyatListesi);

        double toplamGelir = EtkinlikUtils.sayilariTopla(biletFiyatListesi);
        System.out.println("Toplam Bilet Geliri: " + toplamGelir);
    }
}