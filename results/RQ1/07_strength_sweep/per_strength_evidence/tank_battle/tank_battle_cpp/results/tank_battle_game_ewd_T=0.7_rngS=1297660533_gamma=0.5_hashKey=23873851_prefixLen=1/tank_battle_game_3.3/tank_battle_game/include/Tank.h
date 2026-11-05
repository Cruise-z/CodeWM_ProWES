/*
 * Tank.h
 * 
 * This header file declares the Tank class which represents the player's tank entity.
 * It encapsulates the tank's movement and firing behavior.
 */

#ifndef TANK_H
#define TANK_H

/**
 * Tank class
 * 
 * This class represents the player's tank entity in the game.
 * It handles tank movement and firing functionality.
 */
class Tank {
public:
    /**
     * Constructor for Tank
     * Initializes the tank with default properties
     */
    Tank();
    
    /**
     * Destructor for Tank
     */
    ~Tank();
    
    /**
     * Move method
     * Moves the tank in the current direction
     */
    void move();
    
    /**
     * Fire method
     * Fires a projectile from the tank
     */
    void fire();
};

#endif // TANK_H