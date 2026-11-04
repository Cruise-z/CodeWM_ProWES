#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <memory>

// Forward declaration of Tank class
class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection with tanks. It maintains its position
 * and handles interactions with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * This method updates the projectile's position based on its velocity
     * and time elapsed since last update.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a tank
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision detected
     * @return false if no collision detected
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
    float x_; ///< Current x-coordinate of the projectile
    float y_; ///< Current y-coordinate of the projectile
    static constexpr float kVelocity_ = 1.0f; ///< Constant velocity for projectile movement
};

#endif // PROJECTILE_H