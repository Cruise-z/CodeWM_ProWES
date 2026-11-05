#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and state of a projectile,
 * including its position, movement capabilities, and collision detection logic.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at the specified position
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the projectile forward
     * 
     * Updates the projectile's position based on its current velocity
     */
    void move();

    /**
     * @brief Check if this projectile collides with a tank
     * 
     * @param tank The tank to check collision against
     * @return true If the projectile and tank are within collision distance
     * @return false If the projectile and tank are too far apart
     */
    bool check_collision(const Tank& tank) const;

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
    float x_;  ///< Current x-coordinate of the projectile
    float y_;  ///< Current y-coordinate of the projectile
    static constexpr float kVelocity_ = 1.0f;  ///< Movement velocity per step
    static constexpr float kCollisionRadius_ = 1.0f;  ///< Collision detection radius
};

#endif // PROJECTILE_H