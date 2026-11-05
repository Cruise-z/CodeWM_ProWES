/*
 * Tank.h
 * 
 * This file declares the Tank class which represents a tank entity in the game.
 */

#ifndef TANK_H
#define TANK_H

#include "Projectile.h"
#include <memory>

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
     * This method moves the tank according to game rules.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile.
     * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank position and state could be added here
    // For now, keeping it simple as per the interface design
};

#endif // TANK_H