/*
 * Tank.h
 *
 * This header file defines the Tank class which represents a tank entity
 * in the TankGame. It handles tank movement and firing behavior.
 */

#ifndef TANK_H
#define TANK_H

/**
 * Tank class
 *
 * This class represents a tank entity in the game. It encapsulates the
 * behaviors related to tank movement and firing projectiles.
 */
class Tank {
public:
    /**
     * Constructor for Tank
     *
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * Destructor for Tank
     *
     * Cleans up any resources used by the tank.
     */
    ~Tank();

    /**
     * Move the tank
     *
     * This method updates the tank's position based on its current direction
     * and speed. Implementation details are left to the concrete implementation.
     */
    void move();

    /**
     * Fire a projectile
     *
     * This method creates and launches a projectile from the tank's position
     * in the tank's current direction. Implementation details are left to
     * the concrete implementation.
     */
    void fire();
};

#endif // TANK_H