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
 * and firing functionalities.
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
     * Move the tank
     *
     * This method updates the tank's position based on its movement logic.
     */
    void move();

    /**
     * Fire a projectile
     *
     * This method creates and fires a projectile from the tank's position.
     */
    void fire();
};

#endif // TANK_H