package model;
import javax.persistence.*;
@Entity
public class Sach {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int masach;
	private String tuade;
	private int gia;
	
	
	//quanhe
	@ManyToOne
	@JoinColumn(name = "maloai")
	private Loaisach ls;


	public Sach(int masach, String tuade, int gia) {
		super();
		this.masach = masach;
		this.tuade = tuade;
		this.gia = gia;
	}
	
	public Sach(int masach, String tuade, int gia, Loaisach ls) {
		super();
		this.masach = masach;
		this.tuade = tuade;
		this.gia = gia;
		this.ls = ls;
	}

	public Sach() {
		super();
	}


	public Sach(String tuade, int gia) {
		super();
		this.tuade = tuade;
		this.gia = gia;
	}


	public int getMasach() {
		return masach;
	}


	public void setMasach(int masach) {
		this.masach = masach;
	}


	public String getTuade() {
		return tuade;
	}


	public void setTuade(String tuade) {
		this.tuade = tuade;
	}


	public int getGia() {
		return gia;
	}


	public void setGia(int gia) {
		this.gia = gia;
	}


	public Loaisach getLs() {
		return ls;
	}


	public void setLs(Loaisach ls) {
		this.ls = ls;
	}


	@Override
	public String toString() {
		return "Sach [masach=" + masach + ", tuade=" + tuade + ", gia=" + gia + "]";
	}
	
	
}
