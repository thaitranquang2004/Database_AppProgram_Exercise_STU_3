package model;

import java.util.List;

import javax.persistence.*;

@Entity
public class Loaisach {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int maloai;
	private String tenloai;
	
	
	
	//quanhe
	@OneToMany(mappedBy = "ls", cascade = CascadeType.REMOVE, fetch = FetchType.LAZY)
	private List<Sach>  sachs;



	public Loaisach(int maloai, String tenloai) {
		super();
		this.maloai = maloai;
		this.tenloai = tenloai;
	}



	public Loaisach() {
		super();
	}



	public int getMaloai() {
		return maloai;
	}



	public void setMaloai(int maloai) {
		this.maloai = maloai;
	}



	public String getTenloai() {
		return tenloai;
	}



	public void setTenloai(String tenloai) {
		this.tenloai = tenloai;
	}



	public List<Sach> getSachs() {
		return sachs;
	}



	public void setSachs(List<Sach> sachs) {
		this.sachs = sachs;
	}



	@Override
	public String toString() {
		return "Loaisach [maloai=" + maloai + ", tenloai=" + tenloai + "]";
	}
	
}
