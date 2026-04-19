package domen;

import java.util.Date;
import java.util.Objects;

public class KucnaHemija extends Artikal {
private Date rokTrajanja;

public KucnaHemija(Date rokTrajanja) {
	super();
	this.rokTrajanja = rokTrajanja;
}

public Date getRokTrajanja() {
	return rokTrajanja;
}

public void setRokTrajanja(Date rokTrajanja) {
	
	if(rokTrajanja.before(new Date()))
		throw new IllegalArgumentException("mora biti datum u buducnosti");
	else
	this.rokTrajanja = rokTrajanja;
}

@Override
public int hashCode() {
	final int prime = 31;
	int result = super.hashCode();
	result = prime * result + Objects.hash(rokTrajanja);
	return result;
}

@Override
public boolean equals(Object obj) {
	if (this == obj)
		return true;
	if (!super.equals(obj))
		return false;
	if (getClass() != obj.getClass())
		return false;
	KucnaHemija other = (KucnaHemija) obj;
	return Objects.equals(rokTrajanja, other.rokTrajanja);
}

@Override
public String toString() {
	return "KucnaHemija [rokTrajanja=" + rokTrajanja + ", getNaziv()=" + getNaziv() + ", getBroj()=" + getBroj()
			+ ", getOpis()=" + getOpis() + ", getKolicina()=" + getKolicina() + ", toString()=" + super.toString()
			+ ", getClass()=" + getClass() + "]";
}



}
