package dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;

import model.Sach;
import uti.HibernateUti;

public class SachDAO {
	public List<Sach> findAll(){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		List<Sach> list=em.createQuery("from Sach").getResultList(); 
		em.close();
		return list;
	}
	public Sach findByID(int id){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		 
		Sach ls=em.find(Sach.class,id);
				
		em.close();
		return ls;
	}
	public void insert(Sach ls){
		EntityManagerFactory emf=HibernateUti.getEntityMF();
		EntityManager em=emf.createEntityManager();
		
		em.getTransaction().begin();
		
		em.persist(ls);
		em.getTransaction().commit();
				
		em.close();
		
	}
	public void update(Sach ls){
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
		
		Sach ls=em.find(Sach.class,id);
		em.remove(ls);
		
		em.getTransaction().commit();
				
		em.close();
		
	}
}
