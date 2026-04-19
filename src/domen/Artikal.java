package domen;

public class Artikal {
private String naziv;
private int broj;
private String opis;
private int kolicina;
public Artikal() {
	// TODO Auto-generated constructor stub
}
public String getNaziv() {
	return naziv;
}
public void setNaziv(String naziv) {
	this.naziv = naziv;
}
public int getBroj() {
	return broj;
}
public void setBroj(int broj) {
	this.broj = broj;
}
public String getOpis() {
	return opis;
}
public void setOpis(String opis) {
	this.opis = opis;
}
public int getKolicina() {
	return kolicina;
}
public void setKolicina(int kolicina) {
	this.kolicina = kolicina;
}
public Artikal(String naziv, int broj, String opis, int kolicina) {
	super();
	this.naziv = naziv;
	this.broj = broj;
	this.opis = opis;
	this.kolicina = kolicina;
}

}
