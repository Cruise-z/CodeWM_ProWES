#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile entity representing a bullet fired by a tank.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object.
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     * @param dx Horizontal velocity component
     * @param dy Vertical velocity component
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Move the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile collides with a target.
     * @param target_x X-coordinate of the target
     * @param target_y Y-coordinate of the target
     * @param target_radius Radius of the target
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(float target_x, float target_y, float target_radius) const;

    /**
     * @brief Get the current x-coordinate of the projectile.
     * @return Current x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile.
     * @return Current y-coordinate
     */
    float get_y() const;

private:
    float x_;        //!< Current x-coordinate of the projectile
    float y_;        //!< Current y-coordinate of the projectile
    float dx_;       //!< Horizontal velocity component
    float dy_;       //!< Vertical velocity component
};

#endif // PROJECTILE_H