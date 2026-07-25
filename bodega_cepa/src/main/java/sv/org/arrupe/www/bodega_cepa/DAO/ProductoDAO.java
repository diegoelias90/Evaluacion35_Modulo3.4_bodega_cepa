/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.www.bodega_cepa.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ejb.Stateless;
import java.util.List;

import sv.org.arrupe.www.bodega_cepa.model.Producto;
/**
 *
 * @author djelo
 */
@Stateless
public class ProductoDAO {
    
    @PersistenceContext(unitName = "bodega_cepa")
    private EntityManager em;
    
    public List<Producto> listar(){
        return em.createQuery("select p from Producto p", Producto.class).getResultList();
    }
    
    public Producto buscarPorId(int id){
        return em.find(Producto.class, id);
    }
    
    public void agregar(Producto producto) {
        em.persist(producto);
    }

    public void editar(Producto producto) {
        em.merge(producto);
    }

    public void eliminar(int id) {
        Producto producto = em.find(Producto.class, id);
        if (producto != null) {
            em.remove(producto);
        }
    }
}
