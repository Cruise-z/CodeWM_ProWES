#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile entity representing a bullet fired by a tank.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at a specified position.
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile collides with an object at given coordinates.
     * 
     * @param obj_x X-coordinate of the object to check collision against
     * @param obj_y Y-coordinate of the object to check collision against
     * @return true if collision occurs
     * @return false if no collision occurs
     */
    bool check_collision(float obj_x, float obj_y) const;

    /**
     * @brief Get the current x-coordinate of the projectile.
     * 
     * @return float Current x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile.
     * 
     * @return float Current y-coordinate
     */
    float get_y() const;

private:
    float x_;  //!< Current x-coordinate of the projectile
    float y_;  //!< Current y-coordinate of the projectile
    static constexpr float kVelocityY_ = 1.0f;  //!< Vertical velocity of the projectile
};

#endif // PROJECTILE_H