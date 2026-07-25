/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.www.bodega_cepa.DAO;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ejb.Stateless;
import java.util.List;
import sv.org.arrupe.www.bodega_cepa.model.Categoria;
/**
 *
 * @author djelo
 */
@Stateless
public class CategoriaDAO {
    
    @PersistenceContext(unitName="bodega_cepa")
    private EntityManager em;
    
    public List<Categoria> listar(){
        return em.createQuery("select c from Categoria c", Categoria.class).getResultList();
    }
    
    public Categoria buscarPorId(int id){
        return em.find(Categoria.class, id);
    }
    
    public void agregar(Categoria categoria){
        em.persist(categoria);
    }
    
    public void editar(Categoria categoria){
        em.merge(categoria);
    }
    
    public void eliminar(int id){
        Categoria categoria = em.find(Categoria.class, id);
        if(categoria != null){
            em.remove(categoria);
        }
    }
}
