#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x The initial x coordinate
     * @param y The initial y coordinate
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity
     * 
     * This method updates the projectile's position based on its internal velocity.
     */
    void move();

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

    /**
     * @brief Check if the projectile collides with an object at given coordinates
     * 
     * @param obj_x The x coordinate of the object to check against
     * @param obj_y The y coordinate of the object to check against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(float obj_x, float obj_y) const;

private:
    float x_;  ///< Current x coordinate of the projectile
    float y_;  ///< Current y coordinate of the projectile
    static constexpr float kVelocityY_ = 1.0f;  ///< Vertical velocity of the projectile
};

#endif // PROJECTILE_H