package Rest;

import java.util.List;

import Entities.Usuario;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuariosResource {

    @GET
    public List<Usuario> listar() {
        return Usuario.listAll();
    }

    @POST
    @Transactional
    public void agregar(Usuario u) {
        u.persist();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public void actualizar(@PathParam("id") Long id, Usuario u) {
        Usuario existente = Usuario.findById(id);
        if (existente != null) {
            existente.nombre = u.nombre;
            existente.correo = u.correo;
            existente.persist();
        }
    }

    @DELETE
    @Path("/{id}")
    public void borrar(@PathParam("id") Long id) {
        Usuario.deleteById(id);
    }
}
