package com.videojuegos.dao;

import com.videojuegos.modelo.Producto;
import jakarta.persistence.*;
import java.util.List;

public class ProductoDAOImpl implements IProductoDAO {

    private EntityManagerFactory emf = Persistence.createEntityManagerFactory("videojuegosPU");

    @Override
    public void insertar(Producto p) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(p);
            tx.commit();
        } finally {
            em.close();
        }
    }

    @Override
    public List<Producto> listarTodos() {
        EntityManager em = emf.createEntityManager();
        return em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
    }

    @Override
    public void eliminar(int id) {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Producto p = em.find(Producto.class, id);
            if (p != null) em.remove(p);
            tx.commit();
        } finally {
            em.close();
        }
    }
}
