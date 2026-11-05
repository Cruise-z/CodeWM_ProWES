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
     * This method implements the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check for collision
     * 
     * This method checks if the projectile has collided with something.
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state could be added here if needed
    // For now, keeping it simple as per the interface design
};

#endif // PROJECTILE_H