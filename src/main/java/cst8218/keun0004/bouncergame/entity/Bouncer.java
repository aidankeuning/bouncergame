/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package cst8218.keun0004.bouncergame.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import java.io.Serializable;
import jakarta.ejb.Schedule;

/**
 * This class defines the properties of a bouncer and how they are allowed to move.
 * @author aidan
 */
@Entity
public class Bouncer implements Serializable {

    private static final long serialVersionUID = 1L;
    
    /**
     * Default bouncer size in pixels
     */
    private static final Integer INITIAL_SIZE = 64;
    
    /**
     * Acceleration applied to the bouncer's movement speed.
     */
    private static final Integer GRAVITY_ACCEL = 1;
    
    /**
     * The horizontal bound of the bouncer area.
     */
    private static final Integer FRAME_WIDTH = 240;
    
    /**
     * The vertical bound of the bouncer area.
     */
    private static final Integer FRAME_HEIGHT = 240;
    
    /**
     * The rate at which a bouncer's speed decays post-bounce.
     */
    private static final Integer DECAY_RATE = 1;
    
    /**
     * The maximum speed at which a bouncer can fall.
     */
    private static final Integer MAX_SPEED = 100;
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    
    /**
     * Size of the bouncer's sprite in pixels.
     */
    protected Integer size = 16;
    
    /**
     * The bouncer's position along the X-axis.
     */
    protected Integer x = 0;
    
    /**
     * The bouncer's position along the Y-axis. 
     */
    protected Integer y = 0;
    
    /**
     * Rate of travel along the y-axis in pixels / second.
     */
    protected Integer ySpeed = 0;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
    
    /**
     * Get the value of x
     * @return x
     */
    public Integer getX(){
        return x;
    }
    
    /**
     * Set the value of x
     * @param x 
     */
    public void setX(Integer x){
        if (x < 0){
            this.x = 0;
        } else if (x > FRAME_WIDTH){
            this.x = FRAME_WIDTH;
        } else {
            this.x = x;
        }
    }
    
    /**
     * Get the value of y
     * @return y
     */
    public Integer getY(){
        return y;
    }
    
    /**
     * Set the value of y
     * @param y
     */
    public void setY(Integer y){
        if (y < 0){
            this.y = 0;
        } else if (y > FRAME_HEIGHT){
            this.y = FRAME_HEIGHT;
        } else {
            this.y = y;
        }
    }
    
    /**
     * Get the size of the bouncer
     * @return size;
     */
    public Integer getSize(){
        return size;
    }
    
    /**
     * Set the size of the bouncer
     * @param size 
     */
    public void setSize(Integer size){
        this.size = size;
    }
    
    /**
     * Get the vertical speed
     * @return ySpeed
     */
    public Integer getYSpeed(){
        return ySpeed;
    }
    
    /**
     * Set the speed of the bouncer
     * @param ySpeed 
     */
    public void setYSpeed(Integer ySpeed){
        this.ySpeed = ySpeed;
    }
    
    /**
     * Updates the position of the bouncer to simulate the passing of time.
     */
    @Schedule(second = "*", minute = "*", hour = "*", persistent = false)
    public void timeStep(){
        if (this.y >= FRAME_HEIGHT && ySpeed > 0){  //if bouncer reaches bottom of frame, reverse trajectory
            ySpeed *= -1;
        } else if (ySpeed < 0){                     //if bouncer is travelling up, decay speed by 1
            ySpeed += DECAY_RATE;
        } else if (ySpeed < MAX_SPEED){             //if bouncer is falling, accelerate by 1
            ySpeed += GRAVITY_ACCEL;
        }
        this.setY(y + ySpeed);                      //update bouncer's position
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Bouncer)) {
            return false;
        }
        Bouncer other = (Bouncer) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "cst8218.keun0004.bouncergame.entity.Bouncer[ id=" + id + " ]";
    }
    
}
