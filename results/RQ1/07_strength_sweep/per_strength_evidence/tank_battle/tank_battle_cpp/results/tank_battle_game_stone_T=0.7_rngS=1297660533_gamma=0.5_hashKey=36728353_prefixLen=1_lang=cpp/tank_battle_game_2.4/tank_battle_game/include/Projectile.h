#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * its movement and collision detection capabilities.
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
     * This method handles the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check for collisions with other entities
     * 
     * This method determines if the projectile has collided with any other
     * game entities (e.g., tanks, walls).
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H