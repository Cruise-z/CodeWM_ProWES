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
     * @brief Move the projectile in the game world
     * 
     * This method implements the projectile's movement logic.
     */
    void move();

    /**
     * @brief Check for collision with other game entities
     * 
     * This method determines if the projectile has collided with any obstacles or targets.
     * 
     * @return bool True if collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H