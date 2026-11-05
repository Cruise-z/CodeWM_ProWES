#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection. It manages the projectile's position, velocity,
 * and lifecycle.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at default position (0, 0) with zero velocity
     */
    Projectile();

    /**
     * @brief Construct a new Projectile object at specified position with specified velocity
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param vel_x Velocity in x direction
     * @param vel_y Velocity in y direction
     */
    Projectile(float x, float y, float vel_x, float vel_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity
     * 
     * Updates the projectile's position according to its current velocity.
     */
    void move();

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * Determines whether this projectile occupies the same position as another projectile.
     * 
     * @param other The other projectile to check against
     * @return true if the projectiles occupy the same position
     * @return false if the projectiles do not occupy the same position
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return float The x coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return float The y coordinate
     */
    float get_y() const;

private:
    float x_;         ///< Current x coordinate
    float y_;         ///< Current y coordinate
    float vel_x_;     ///< Velocity in x direction
    float vel_y_;     ///< Velocity in y direction
};

#endif // PROJECTILE_H