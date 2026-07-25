package sv.org.arrupe.www.bodega_cepa.rest;

import sv.org.arrupe.www.bodega_cepa.model.Producto;
import sv.org.arrupe.www.bodega_cepa.model.Categoria;
import sv.org.arrupe.www.bodega_cepa.DAO.ProductoDAO;
import sv.org.arrupe.www.bodega_cepa.DAO.CategoriaDAO;

import jakarta.inject.Inject;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("productos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProductoResource {

    @Inject
    private ProductoDAO productoDAO;

    @Inject
    private CategoriaDAO categoriaDAO;

    // GET /api/productos  -> lista completa
    @GET
    public List<Producto> listar() {
        return productoDAO.listar();
    }

    // GET /api/productos/{id}
    @GET
    @Path("{id}")
    public Response buscarPorId(@PathParam("id") int id) {
        Producto p = productoDAO.buscarPorId(id);
        if (p == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Producto no encontrado\"}")
                    .build();
        }
        return Response.ok(p).build();
    }

    // POST /api/productos
    @POST
    public Response agregar(Producto producto) {
        // Reasocia la categoría gestionada por JPA a partir del id que vino en el JSON
        if (producto.getCategoria() != null) {
            Categoria cat = categoriaDAO.buscarPorId(producto.getCategoria().getId());
            producto.setCategoria(cat);
        }
        productoDAO.agregar(producto);
        return Response.status(Response.Status.CREATED).entity(producto).build();
    }

    // PUT /api/productos/{id}
    @PUT
    @Path("{id}")
    public Response editar(@PathParam("id") int id, Producto producto) {
        Producto existente = productoDAO.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Producto no encontrado\"}")
                    .build();
        }
        producto.setId(id); // asegura que edite el correcto
        if (producto.getCategoria() != null) {
            Categoria cat = categoriaDAO.buscarPorId(producto.getCategoria().getId());
            producto.setCategoria(cat);
        }
        productoDAO.editar(producto);
        return Response.ok(producto).build();
    }

    // DELETE /api/productos/{id}
    @DELETE
    @Path("{id}")
    public Response eliminar(@PathParam("id") int id) {
        Producto existente = productoDAO.buscarPorId(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND)
                    .entity("{\"error\":\"Producto no encontrado\"}")
                    .build();
        }
        productoDAO.eliminar(id);
        return Response.noContent().build();
    }
}