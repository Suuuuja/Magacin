package domen;

import java.util.Objects;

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
	if(naziv==null || naziv.isEmpty())
		throw new IllegalArgumentException("unesite naziv");
	else
	this.naziv = naziv;
}
public int getBroj() {
	return broj;
}
public void setBroj(int broj) {
	if(broj<0)
		throw new IllegalArgumentException("mora biti pozitivan broj");
	else
	this.broj = broj;
}
public String getOpis() {
	return opis;
}
public void setOpis(String opis) {
	if(opis==null || opis.isEmpty())
		throw new IllegalArgumentException("unesite opis");
	else
	this.opis = opis;
}
public int getKolicina() {
	return kolicina;
}
public void setKolicina(int kolicina) {
	if(kolicina<0)
		throw new IllegalArgumentException("kolicina ne moze biti negativna");
	else
	this.kolicina = kolicina;
}
public Artikal(String naziv, int broj, String opis, int kolicina) {
	super();
	this.naziv = naziv;
	this.broj = broj;
	this.opis = opis;
	this.kolicina = kolicina;
}
@Override
public int hashCode() {
	return Objects.hash(broj, kolicina, naziv, opis);
}
@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (obj == null)
		return false;
	if (getClass() != obj.getClass())
		return false;
	Artikal other = (Artikal) obj;
	return broj == other.broj && kolicina == other.kolicina && Objects.equals(naziv, other.naziv)
			&& Objects.equals(opis, other.opis);
}
@Override
public String toString() {
	return "Artikal [naziv=" + naziv + ", broj=" + broj + ", opis=" + opis + ", kolicina=" + kolicina + "]";
}

}
