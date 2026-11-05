#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game entity that moves and detects collisions.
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
     * @brief Move the projectile in the game world
     * 
     * This method implements the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with something
     * 
     * This method implements the projectile's collision detection logic.
     * 
     * @return true if collision detected, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state could be added here if needed
    // For now, keeping it simple as per the design
};

#endif // PROJECTILE_H