#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It manages the projectile's position
 * and trajectory within the game world.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position with velocity.
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param vel_x Velocity in x direction
     * @param vel_y Velocity in y direction
     */
    explicit Projectile(float x = 0.0f, float y = 0.0f, float vel_x = 0.0f, float vel_y = 0.0f);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity.
     * 
     * Updates the projectile's position according to its current velocity.
     * This method should be called each frame to update the projectile's location.
     */
    void move();

    /**
     * @brief Check if this projectile collides with another projectile.
     * 
     * @param other The other projectile to check collision against
     * @return true if the projectiles collide, false otherwise
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Get the current x-coordinate of the projectile.
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile.
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    // Projectile properties
    float x_;           ///< Current x-coordinate
    float y_;           ///< Current y-coordinate
    float vel_x_;       ///< Velocity in x direction
    float vel_y_;       ///< Velocity in y direction
    static constexpr float kCollisionRadius_ = 0.5f;  ///< Collision detection radius
};

#endif // PROJECTILE_H