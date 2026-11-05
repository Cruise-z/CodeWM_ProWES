/*
 * Tank.h
 * 
 * This header file declares the Tank class which represents a tank entity in the game.
 * The tank can move and fire projectiles.
 */

#ifndef TANK_H
#define TANK_H

/**
 * Tank class
 * 
 * This class represents a tank entity in the game. It handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * Constructor for Tank
     */
    Tank();

    /**
     * Destructor for Tank
     */
    ~Tank();

    /**
     * Moves the tank
     * 
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * Fires a projectile
     * 
     * This method creates and fires a projectile from the tank's position.
     */
    void fire();
};

#endif // TANK_H