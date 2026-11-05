#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement and collision detection.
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
     * @brief Check for collisions with other game objects
     * 
     * This method determines if the projectile has collided with any other
     * game entities such as tanks or obstacles.
     * 
     * @return true if a collision occurred
     * @return false if no collision occurred
     */
    bool check_collision();

private:
    // Projectile position and state variables
    int x_position_;
    int y_position_;
    bool is_active_;
};

#endif // PROJECTILE_H