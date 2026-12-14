package pe.edu.isil.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;
import pe.edu.isil.model.Cliente;
import pe.edu.isil.model.Producto;
import pe.edu.isil.model.Venta;

import java.util.List;

public class TiendaDAO {

    public void guardarProducto(Producto producto) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(producto);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void actualizarProducto(Producto producto) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(producto);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public void eliminarProducto(String codigo) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Producto p = em.find(Producto.class, codigo);
            if (p != null) {
                em.remove(p);
            }
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Producto buscarProductoPorCodigo(String codigo) {
        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.find(Producto.class, codigo);
        }
    }

    public List<Producto> listarProductos() {
        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
        }
    }

    public void guardarCliente(Cliente cliente) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.persist(cliente);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public Cliente buscarClientePorId(int id) {
        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.find(Cliente.class, id);
        }
    }

    public List<Cliente> listarClientes() {
        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.createQuery("SELECT c FROM Cliente c", Cliente.class).getResultList();
        }
    }

    public void registrarVentaTransaccional(Venta venta, Producto productoActualizado) {
        EntityManager em = JpaUtil.getEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            em.merge(productoActualizado);
            em.persist(venta);
            tx.commit();
        } catch (Exception e) {
            if (tx.isActive()) tx.rollback();
            throw e;
        } finally {
            em.close();
        }
    }

    public List<Venta> listarVentas() {
        try (EntityManager em = JpaUtil.getEntityManager()) {
            return em.createQuery("SELECT v FROM Venta v ORDER BY v.id DESC", Venta.class).getResultList();
        }
    }
}