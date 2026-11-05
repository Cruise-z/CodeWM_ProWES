#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including:
 * - Position tracking
 * - Movement capabilities
 * - Collision detection with tanks
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified coordinates
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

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

    /**
     * @brief Move the projectile by one step
     * 
     * This method updates the projectile's position based on its velocity
     */
    void move();

    /**
     * @brief Check if this projectile collides with a given tank
     * 
     * @param tank The tank to check collision against
     * @return true If collision occurs
     * @return false If no collision occurs
     */
    bool check_collision(const Tank& tank) const;

private:
    float x_;  ///< Current x-coordinate of the projectile
    float y_;  ///< Current y-coordinate of the projectile
    float velocity_x_;  ///< X-component of projectile velocity
    float velocity_y_;  ///< Y-component of projectile velocity
    static constexpr float kCollisionRadius = 1.0f;  ///< Radius used for collision detection
};

#endif // PROJECTILE_H