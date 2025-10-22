
public class Stok2 {

	public static void main(String[] args) {
		
		Stok1 urunum = new Stok1("kulaklik", 18.75, 24.25);
		
		urunum.gelen_mali(500);
		urunum.satilan_mali(300);
		
		
		System.out.println("Urun Adi: " + urunum.urun_adi);
		System.out.println("Alis Fiyati: " + urunum.alis_fiyati + "€");
		System.out.println("Satis Fiyati: " + urunum.satis_fiyati + "€");
		System.out.println("Toplam Gelen Urun: " + urunum.gelen_adet);
		System.out.println("Toplam Satilan urun: " + urunum.satilan_adet);
		System.out.println("Kalan Stok: " + urunum.Adedi());
		System.out.println("Birim Basina Kar: " + urunum.tek_urun_kari() + "€");
		System.out.println("Kar Orani: %" + urunum.kar_orani());
		System.out.println("Toplam Alis Maliyet: " + urunum.toplam_alis() + "€");
		System.out.println("Toplam Satis Gelirli: " + urunum.toplam_satis() + "€");
		
	

	}

}
