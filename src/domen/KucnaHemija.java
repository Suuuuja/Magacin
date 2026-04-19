package domen;

import java.sql.Date;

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
	this.rokTrajanja = rokTrajanja;
}

}
