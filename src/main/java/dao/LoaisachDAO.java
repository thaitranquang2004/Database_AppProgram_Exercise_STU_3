package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import model.Loaisach;
import uti.HibernateUti;

public class LoaisachDAO {
	public List<Loaisach> findAll(){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		List<Loaisach> list=em.createQuery("from Loaisach").getResultList(); 
		em.close();
		return list;
	}
	public Loaisach findByID(int id){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		 
		Loaisach ls=em.find(Loaisach.class,id);
				
		em.close();
		return ls;
	}
	public void insert(Loaisach ls){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		
		em.persist(ls);
		em.getTransaction().commit();
				
		em.close();
		
	}
	public void update(Loaisach ls){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		
		em.merge(ls);
		em.getTransaction().commit();
				
		em.close();
		
	}
	public void delete(int id){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		
		Loaisach ls=em.find(Loaisach.class,id);
		em.remove(ls);
		
		em.getTransaction().commit();
				
		em.close();
		
	}
}
