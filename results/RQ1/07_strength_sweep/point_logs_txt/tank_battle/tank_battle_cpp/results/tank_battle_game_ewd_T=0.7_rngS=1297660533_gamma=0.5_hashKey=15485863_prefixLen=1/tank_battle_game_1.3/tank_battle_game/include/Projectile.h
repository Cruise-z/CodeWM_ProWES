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
     * This method handles the projectile's movement logic.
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
    // Projectile position and state could be added here
    // For now, keeping it minimal as per design
    bool has_collided_;
};

#endif // PROJECTILE_H