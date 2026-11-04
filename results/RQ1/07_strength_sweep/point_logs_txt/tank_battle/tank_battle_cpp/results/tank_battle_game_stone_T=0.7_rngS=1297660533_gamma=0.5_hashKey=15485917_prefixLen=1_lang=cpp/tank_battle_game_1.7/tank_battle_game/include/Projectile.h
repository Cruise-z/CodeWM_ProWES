/*
 * Projectile.h
 * 
 * This header file declares the interface for the Projectile class,
 * which represents a projectile entity in the game.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection.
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
     * This method handles the movement logic for the projectile.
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
    // Private member variables can be added here if needed
    // For now, keeping it simple as per the design
};

#endif // PROJECTILE_H