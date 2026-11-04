#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a projectile entity in the game.
 *        It handles projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Move the projectile in the game world
     * 
     * This method should implement the projectile's movement logic,
     * such as updating position based on velocity.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with something
     * 
     * This method should implement collision detection logic,
     * returning true if a collision occurred.
     * 
     * @return true if collision detected
     * @return false if no collision detected
     */
    bool check_collision();

private:
    // Projectile position and state variables could be added here
    // For now, keeping it simple as per the interface design
};

#endif // PROJECTILE_H