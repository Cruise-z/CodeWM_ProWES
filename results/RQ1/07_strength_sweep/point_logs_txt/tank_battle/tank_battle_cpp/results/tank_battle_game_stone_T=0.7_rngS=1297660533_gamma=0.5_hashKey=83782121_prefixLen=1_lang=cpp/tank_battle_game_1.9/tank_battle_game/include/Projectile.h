#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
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
     * @brief Check if the projectile has collided
     * 
     * This method determines whether the projectile has collided with
     * something (e.g., an obstacle or target).
     * 
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision();

private:
    // Projectile position and state could be added here
    // For now, keeping it simple as per the design
    bool collided_;
};

#endif // PROJECTILE_H