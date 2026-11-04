/*
 * Tank.h
 * 
 * This header file declares the interface for the Tank class,
 * which represents a tank entity in the game.
 */

#ifndef TANK_H
#define TANK_H

#include <memory>
#include "Projectile.h"

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank, including movement
 * and firing projectiles.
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
     * This method updates the tank's position based on its current
     * direction and speed.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * This method creates and returns a new projectile object
     * that originates from the tank's position.
     * 
     * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank properties
    int x_;      ///< X coordinate of the tank's position
    int y_;      ///< Y coordinate of the tank's position
    int speed_;  ///< Speed of the tank movement
};

#endif // TANK_H