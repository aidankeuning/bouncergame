/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cst8218.keun0004.bouncergame.service;

import cst8218.keun0004.bouncergame.entity.Bouncer;
import jakarta.ejb.Stateless;
import jakarta.json.JsonObject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.ws.rs.NotFoundException;
import jakarta.ws.rs.core.Response;


/**
 * The main interface to the database.
 * @author aidan
 */
@Stateless
@Path("cst8218.keun0004.bouncergame.entity.bouncer")
public class BouncerFacadeREST extends AbstractFacade<Bouncer> {
    @PersistenceContext(unitName = "bouncer")
    private EntityManager em;
    
    public BouncerFacadeREST() {
        super(Bouncer.class);
    }

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }
    
    /**
     * Creates a new bouncer in the database.
     * @param entity 
     */
    @POST
    @Override
    @Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public void create(Bouncer entity) {
        super.create(entity);
    }

    /**
     * Modifies the bouncer with the specified ID.
     * @param id
     * @param entity    The specified bouncer with changes applied.
     */
    @PUT
    @Path("{id}")
    @Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public void edit(@PathParam("id") Long id, Bouncer entity) {
        super.edit(entity);
    }
    
    /**
     * Updates specified fields of a bouncer.
     * @param id
     * @param entity 
     */
    @PATCH
    @Path("{id}")
    @Consumes({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public Response patch(@PathParam("id") Long id, JsonObject patchData){
        //TODO
        Bouncer b = patchBouncer(id, patchData);  
        return Response.ok(b).build();
    }
    
    /**
     * 
     * @param id
     * @param patchData
     * @return 
     */
    public Bouncer patchBouncer(Long id, JsonObject patchData){
        Bouncer b = super.find(id);
        
        if (b == null){
            throw new NotFoundException();
        }
        
        if (patchData.containsKey("size")){
            b.setSize(patchData.getInt("size"));
        }
        
        if (patchData.containsKey("x")){
            b.setX(patchData.getInt("x"));
        }
        
        if (patchData.containsKey("y")){
            b.setX(patchData.getInt("y"));
        }
        
        if (patchData.containsKey("ySpeed")){
            b.setX(patchData.getInt("ySpeed"));
        }
        
        return em.merge(b);
    }

    /**
     * Removes the bouncer with the specified ID from the database.
     * @param id 
     */
    @DELETE
    @Path("{id}")
    public void remove(@PathParam("id") Long id) {
        super.remove(super.find(id));
    }

    /**
     * Retrieves the bouncer with the specified ID.
     * @param id
     * @return A bouncer with the requested ID.
     */
    @GET
    @Path("{id}")
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public Bouncer find(@PathParam("id") Long id) {
        return super.find(id);
    }

    /**
     * Retrieves all bouncers from the database.
     * @return A list of all bouncers in the database.
     */
    @GET
    @Override
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public List<Bouncer> findAll() {
        return super.findAll();
    }

    /**
     * Retrieves bouncers within the specified range of IDs.
     * @param from
     * @param to
     * @return 
     */
    @GET
    @Path("{from}/{to}")
    @Produces({MediaType.APPLICATION_XML, MediaType.APPLICATION_JSON})
    public List<Bouncer> findRange(@PathParam("from") Integer from, @PathParam("to") Integer to) {
        return super.findRange(new int[]{from, to});
    }

    /**
     * Returns the number of entity instances in the database.
     * @return entity count
     */
    @GET
    @Path("count")
    @Produces(MediaType.TEXT_PLAIN)
    public String countREST() {
        return String.valueOf(super.count());
    }
    
}
