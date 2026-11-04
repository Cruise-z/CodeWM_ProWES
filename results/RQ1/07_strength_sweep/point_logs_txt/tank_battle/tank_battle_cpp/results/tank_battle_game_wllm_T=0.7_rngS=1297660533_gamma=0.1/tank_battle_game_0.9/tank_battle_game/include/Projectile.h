#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile forward
     * 
     * This method updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true If the projectile and tank are within collision distance
     * @return false If the projectile and tank are too far apart
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return float Current x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return float Current y-coordinate
     */
    float get_y() const;

private:
    float x_; ///< Current x-coordinate
    float y_; ///< Current y-coordinate
    static constexpr float kVelocity_ = 1.0f; ///< Projectile movement speed
    static constexpr float kCollisionRadius_ = 2.0f; ///< Distance for collision detection
};

#endif // PROJECTILE_H