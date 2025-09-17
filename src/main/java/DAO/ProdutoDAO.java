package DAO;

import jakarta.persistence.*;
import model.Produto;

import java.util.List;

public class ProdutoDAO {
    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory("LojaPU");

    public void salvar(Produto p) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        if (p.getCodigo() == null) {
            em.persist(p);
        } else {
            em.merge(p);  
        }
        em.getTransaction().commit();
        em.close();
    }

    public void remover(int codigo) {
        EntityManager em = emf.createEntityManager();
        Produto p = em.find(Produto.class, codigo);
        if (p != null) {
            em.getTransaction().begin();
            em.remove(p);
            em.getTransaction().commit();
        }
        em.close();
    }

    public Produto buscar(int codigo) {
        EntityManager em = emf.createEntityManager();
        Produto p = em.find(Produto.class, codigo);
        em.close();
        return p;
    }

    public List<Produto> listarTodos() {
        EntityManager em = emf.createEntityManager();
        List<Produto> produtos = em.createNamedQuery("Produto.findAll", Produto.class).getResultList();
        em.close();
        return produtos;
    }

	public void editar(Produto p) {
		 EntityManager em = emf.createEntityManager();
		    em.getTransaction().begin();
		    em.merge(p); 
		    em.getTransaction().commit();
		    em.close();
	}
}