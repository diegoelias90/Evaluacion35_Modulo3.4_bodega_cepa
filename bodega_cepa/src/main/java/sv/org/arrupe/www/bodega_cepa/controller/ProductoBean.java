package sv.org.arrupe.www.bodega_cepa.controller;

import sv.org.arrupe.www.bodega_cepa.model.Producto;
import sv.org.arrupe.www.bodega_cepa.model.Categoria;
import sv.org.arrupe.www.bodega_cepa.DAO.ProductoDAO;
import sv.org.arrupe.www.bodega_cepa.DAO.CategoriaDAO;

import jakarta.inject.Named;
import jakarta.inject.Inject;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.application.FacesMessage;
import jakarta.faces.context.FacesContext;
import java.io.Serializable;
import java.util.List;

@Named
@ViewScoped
public class ProductoBean implements Serializable {

    @Inject
    private ProductoDAO productoDAO;
    @Inject
    private CategoriaDAO categoriaDAO;

    private List<Producto> productos;
    private List<Categoria> categorias;
    private Producto pSel;
    private int idCatSel;
    private int idProducto;   // <-- NUEVO: recibe el id por la URL

    @jakarta.annotation.PostConstruct
    public void init() {
        cargarProductos();
        cargarCategorias();
        pSel = new Producto();
    }

    public void cargarProductos() {
        productos = productoDAO.listar();
    }

    public void cargarCategorias() {
        categorias = categoriaDAO.listar();
    }

    // <-- NUEVO: lo llama el f:viewAction de editar y detalle
    public void cargarProductoParaEditar() {
        if (idProducto != 0) {
            pSel = productoDAO.buscarPorId(idProducto);
            if (pSel != null && pSel.getCategoria() != null) {
                idCatSel = pSel.getCategoria().getId();
            }
        }
    }

    // ---- Navegación ----

    public String irAgregar() {
        pSel = new Producto();
        return "agregarProducto?faces-redirect=true";
    }

    public String irEditar(Producto producto) {
        // Ahora manda el id por la URL en vez de guardar el objeto
        return "editarProducto?faces-redirect=true&id=" + producto.getId();
    }

    public String irDetalle(Producto producto) {
        return "detalleProducto?faces-redirect=true&id=" + producto.getId();
    }

    public String irIndex() {
        return "index?faces-redirect=true";
    }

    // ---- Acciones CRUD ----

    public String guardar() {
        Categoria cat = categoriaDAO.buscarPorId(idCatSel);
        pSel.setCategoria(cat);

        if (pSel.getId() == 0) {
            productoDAO.agregar(pSel);
            mensaje("Producto agregado correctamente");
        } else {
            productoDAO.editar(pSel);
            mensaje("Producto actualizado correctamente");
        }

        cargarProductos();
        pSel = new Producto();
        return "index?faces-redirect=true";
    }

    public void eliminar(int id) {
        productoDAO.eliminar(id);
        cargarProductos();
        mensaje("Producto eliminado correctamente");
    }

    private void mensaje(String texto) {
        FacesContext.getCurrentInstance().addMessage(null,
                new FacesMessage(FacesMessage.SEVERITY_INFO, texto, null));
    }

    // ---- Getters y setters ----

    public List<Producto> getProductos() {
        return productos;
    }

    public List<Categoria> getCategorias() {
        return categorias;
    }

    public Producto getProductoSeleccionado() {
        return pSel;
    }

    public void setProductoSeleccionado(Producto pSel) {
        this.pSel = pSel;
    }

    public int getIdCategoriaSeleccionada() {
        return idCatSel;
    }

    public void setIdCategoriaSeleccionada(int idCatSel) {
        this.idCatSel = idCatSel;
    }

    public int getIdProducto() {          // <-- NUEVO
        return idProducto;
    }

    public void setIdProducto(int idProducto) {   // <-- NUEVO
        this.idProducto = idProducto;
    }
}