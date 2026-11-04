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
     * @brief Check for collision with obstacles or targets
     * 
     * This method determines if the projectile has collided with anything.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state variables could be added here
    // For now, keeping it minimal as per the design
};

#endif // PROJECTILE_H