/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */

package cst8218.keun0004.bouncergame.service;

import jakarta.ejb.Stateless;
import jakarta.ejb.LocalBean;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import cst8218.keun0004.bouncergame.entity.Bouncer;

/**
 * Mediates communications between the controller/Named bean and the database.
 * @author aidan
 */
@Stateless
@LocalBean
public class BouncerFacade extends AbstractFacade<Bouncer> {
    @PersistenceContext(unitName = "bouncer")
    private EntityManager em;

    @Override
    protected EntityManager getEntityManager() {
        return em;
    }

    public BouncerFacade() {
        super(Bouncer.class);
    }
    // Add business logic below. (Right-click in editor and choose
    // "Insert Code > Add Business Method")
}
