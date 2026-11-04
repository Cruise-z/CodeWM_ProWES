/*
 * Tank.h
 * 
 * This file declares the Tank class which represents a tank entity in the game.
 * It encapsulates the behavior of tank movement and firing projectiles.
 */

#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and
 * firing projectiles.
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
     * This method updates the tank's position in the game world.
     * Implementation details are left to the concrete implementation.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile object.
     * The projectile is initialized with the tank's current position.
     * 
     * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank position and state variables would typically be here
    // For this interface, we're focusing on the public API only
};

#endif // TANK_H