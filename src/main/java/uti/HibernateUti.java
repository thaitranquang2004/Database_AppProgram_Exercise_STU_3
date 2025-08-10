package uti;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class HibernateUti {
	private static EntityManagerFactory emf=null;
	public static EntityManagerFactory getEntityMF() {
		if(emf==null) {
			emf=Persistence.createEntityManagerFactory("qlsach");
		}
		return emf;
	}
}
