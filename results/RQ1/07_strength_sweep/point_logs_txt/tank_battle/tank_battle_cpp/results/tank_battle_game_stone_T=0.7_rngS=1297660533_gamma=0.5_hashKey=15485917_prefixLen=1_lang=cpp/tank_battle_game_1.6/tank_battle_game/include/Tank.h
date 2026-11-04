/*
 * Tank.h
 * 
 * This header file declares the Tank class which represents a tank entity
 * in the TankGame application.
 */

#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object
     */
    Tank();

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank
     * 
     * This method handles the logic for moving the tank within the game world.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method handles the logic for firing a projectile from the tank.
     * It creates a new projectile that will travel in the direction the tank is facing.
     */
    void fire();
};

#endif // TANK_H