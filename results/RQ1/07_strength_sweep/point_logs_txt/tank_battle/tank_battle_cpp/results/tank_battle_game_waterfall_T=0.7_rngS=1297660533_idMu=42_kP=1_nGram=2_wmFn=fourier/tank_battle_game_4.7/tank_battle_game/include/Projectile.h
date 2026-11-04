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
     * This method updates the projectile's position based on game rules.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with something
     * 
     * @return true if collision detected, false otherwise
     */
    bool check_collision();

private:
    // Projectile position and state could be added here if needed
    // For now, keeping it simple as per the design
};

#endif // PROJECTILE_H