/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SingletonEjbClass.java to edit this template
 */
package cst8218.keun0004.bouncergame.game;

import jakarta.ejb.Singleton;
import jakarta.ejb.LocalBean;
import jakarta.ejb.Startup;
import jakarta.ejb.Schedule;
import jakarta.ejb.EJB;
import cst8218.keun0004.bouncergame.entity.Bouncer;
import cst8218.keun0004.bouncergame.service.BouncerFacade;
import java.util.List;

/**
 * Holds the game logic for the bouncer game.
 * @author aidan
 */
@Singleton
@Startup
@LocalBean
public class BouncerGame {
    
    /**
     * An instance of the EJB which enables this class to access the database.
     */
    @EJB private BouncerFacade bouncerFacade;
    
    /**
     * Triggers the timeStep logic in all instances of bouncer in the database.
     */
    @Schedule(hour="*", minute="*", second="*", persistent=false)
    public void simulateTimeStep() {
        //update all the Bouncers and save changes to the database
        List<Bouncer> bouncers = bouncerFacade.findAll();
        for (Bouncer bouncer : bouncers) {
            bouncer.timeStep();
            bouncerFacade.edit(bouncer);
        }
    }
    
}
