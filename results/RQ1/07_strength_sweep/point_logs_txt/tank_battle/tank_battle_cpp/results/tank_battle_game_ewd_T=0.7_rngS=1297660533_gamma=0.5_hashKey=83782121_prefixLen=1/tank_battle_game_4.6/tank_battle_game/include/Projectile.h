#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement and collision detection capabilities.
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
     * This method updates the projectile's position based on its current velocity
     * and direction. Implementation details are left to the specific projectile behavior.
     */
    void move();

    /**
     * @brief Check for collisions
     * 
     * This method determines whether the projectile has collided with any game objects
     * such as tanks or boundaries. Returns true if a collision occurred, false otherwise.
     * 
     * @return true if collision detected
     * @return false if no collision
     */
    bool check_collision();

    /**
     * @brief Get the projectile's X position
     * 
     * @return int current X position
     */
    int get_x() const;

    /**
     * @brief Get the projectile's Y position
     * 
     * @return int current Y position
     */
    int get_y() const;

private:
    // Projectile position and state variables
    int x_position_;
    int y_position_;
    int velocity_x_;
    int velocity_y_;
    bool active_;  // Whether the projectile is currently in play
};

#endif // PROJECTILE_H