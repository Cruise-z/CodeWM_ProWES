#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior and properties of a projectile,
 * including its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param velocity_x X-component of the projectile's velocity
     * @param velocity_y Y-component of the projectile's velocity
     */
    Projectile(float x = 0.0f, float y = 0.0f, float velocity_x = 0.0f, float velocity_y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity
     * 
     * Updates the projectile's position based on its current velocity.
     */
    void move();

    /**
     * @brief Check if this projectile collides with another projectile
     * 
     * @param other The other projectile to check collision against
     * @return true if the projectiles collide, false otherwise
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    float x_; /**< Current x-coordinate of the projectile */
    float y_; /**< Current y-coordinate of the projectile */
    float velocity_x_; /**< X-component of the projectile's velocity */
    float velocity_y_; /**< Y-component of the projectile's velocity */
};

#endif // PROJECTILE_H