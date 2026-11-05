#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile entity representing a bullet fired by a tank.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at position (0, 0).
     */
    Projectile();

    /**
     * @brief Construct a new Projectile object at specified position.
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Projectile(float x, float y);

    /**
     * @brief Move the projectile forward.
     */
    void move();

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

    /**
     * @brief Check if the projectile collides with a target.
     * @param target_x X-coordinate of the target
     * @param target_y Y-coordinate of the target
     * @param target_radius Radius of the target
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(float target_x, float target_y, float target_radius) const;

private:
    float x_;  //!< Current x-coordinate of the projectile
    float y_;  //!< Current y-coordinate of the projectile
};

#endif // PROJECTILE_H