/*
 * Tank.h
 * 
 * This file declares the Tank class which represents a tank entity in the game.
 * It encapsulates the behavior of tank movement and firing.
 */

#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing projectiles.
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
     * This method implements the tank's movement logic.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile fired from the tank.
     * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank position and state could be added here if needed
    // For now, keeping it simple as per the interface design
};

#endif // TANK_H