/*
 * Projectile.h
 * 
 * This file declares the Projectile class which represents a projectile entity in the game.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <stdbool.h>

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method updates the projectile's position based on its current direction
     * and speed.
     */
    void move();

    /**
     * @brief Check for collision with other objects
     * 
     * This method determines whether the projectile has collided with any obstacles
     * or targets in the game world.
     * 
     * @return true if a collision occurred
     * @return false if no collision occurred
     */
    bool check_collision();

private:
    // Projectile properties
    int x_;      ///< X coordinate of the projectile's position
    int y_;      ///< Y coordinate of the projectile's position
    int speed_;  ///< Movement speed of the projectile
    bool active_;///< Flag indicating if the projectile is currently active
};

#endif // PROJECTILE_H