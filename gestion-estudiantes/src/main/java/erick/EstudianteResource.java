package erick;

import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.net.URI;

@Path("/estudiante")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EstudianteResource {
    @Inject
    EstudianteRepository repository;

    @POST
    @Transactional
    public Response registrar(Estudiante estudiante) {
        estudiante.id = null;
        repository.persist(estudiante);
        URI location = URI.create("/estudiante/" + estudiante.id);
        return Response.created(location).entity(estudiante).build();
    }

    @GET
    public Response obtenerTodo() {
        return Response.ok(repository.listAll()).build();
    }

    @GET
    @Path("/{id}")
    public Response obtenerPorId(@PathParam("id") Long id) {
        Estudiante estudiante = repository.findById(id);
        if (estudiante == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(estudiante).build();
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public Response actualizar(@PathParam("id") Long id, Estudiante datos) {
        Estudiante existente = repository.findById(id);
        if (existente == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }

        existente.nombres = datos.nombres;
        existente.apellidos = datos.apellidos;
        existente.ci = datos.ci;
        existente.correo = datos.correo;
        existente.carrera = datos.carrera;
        existente.semestre = datos.semestre;

        return Response.ok(existente).build();
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public Response eliminar(@PathParam("id") Long id) {
        boolean eliminado = repository.deleteById(id);
        if (!eliminado) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}
