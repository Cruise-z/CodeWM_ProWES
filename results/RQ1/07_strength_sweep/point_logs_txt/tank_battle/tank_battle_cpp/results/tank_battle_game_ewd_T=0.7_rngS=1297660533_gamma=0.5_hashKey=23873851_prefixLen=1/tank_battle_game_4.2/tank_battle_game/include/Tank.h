/*
 * Tank.h
 *
 * This header file defines the Tank class which represents a tank entity
 * in the TankGame. It encapsulates the behavior of tank movement and firing.
 */

#ifndef TANK_H
#define TANK_H

/**
 * Tank class
 *
 * This class represents a tank entity in the game. It handles tank movement
 * and firing functionality.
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
     * This method updates the tank's position based on its current direction
     * and speed.
     */
    void move();

    /**
     * Fires a projectile
     *
     * This method creates and launches a projectile from the tank's position
     * in the tank's current direction.
     */
    void fire();
};

#endif // TANK_H