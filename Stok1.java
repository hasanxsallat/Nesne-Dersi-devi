
public class Stok1 {

	public String urun_adi;
	public int gelen_adet;
	public int satilan_adet;
	public double alis_fiyati;
	public double satis_fiyati;
	
	
	public Stok1 (String urun_adi, double alis_fiati, double satis_fiyati) {
		this.satis_fiyati = satis_fiyati;
		this.satilan_adet = 0;
	    this.alis_fiyati = alis_fiyati;
	    this.gelen_adet = 0;
	    this.urun_adi = urun_adi;
		
		
	}
	
	public void gelen_mali(int adet) {
		
		gelen_adet += adet;
		System.out.println(adet + " adet " + urun_adi + " stoga eklendi ");
	}
	
	public void satilan_mali(int adet) {
		
		if (adet > Adedi()) {
			
			System.out.println(" mal yetersiz mevcut miktar: " + Adedi());
		}else {
			
			satilan_adet += adet;
			System.out.println(adet + " adet " + urun_adi + " satildi ");
			
		}
		
		
	}

	public int Adedi() {
		
		
		return gelen_adet - satilan_adet;
	}
	
	public double toplam_alis() {
		
		return gelen_adet * alis_fiyati;
	}
	
	public double toplam_satis() {
		
		return satilan_adet * satis_fiyati;
	}
	
	public double tek_urun_kari() {
		
		return satis_fiyati - alis_fiyati;
		
	}
	
	public double kar_orani() {
		
		if (alis_fiyati == 0) return 0;
		return (tek_urun_kari() / alis_fiyati) * 500;
		
	}

	
	
}
