/*
 * Projectile.h
 * 
 * This file declares the Projectile class which represents a projectile entity in the game.
 * It encapsulates the behavior of projectile movement and collision detection.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement and
 * collision detection.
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
     * This method updates the projectile's position in the game world.
     * Implementation details are left to the concrete implementation.
     */
    void move();

    /**
     * @brief Check for collision
     * 
     * This method determines if the projectile has collided with something.
     * 
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision();

private:
    // Projectile position and state variables would typically be here
    // For this interface, we're focusing on the public API only
};

#endif // PROJECTILE_H