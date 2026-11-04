#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile entity representing a bullet fired by a tank.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx X component of velocity
     * @param dy Y component of velocity
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity
     */
    void move();

    /**
     * @brief Get the current x coordinate of the projectile
     * @return Current x coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * @return Current y coordinate
     */
    float get_y() const;

    /**
     * @brief Check if the projectile collides with a target
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @param target_radius Radius of the target
     * @return True if collision occurred, false otherwise
     */
    bool check_collision(float target_x, float target_y, float target_radius) const;

private:
    float x_;      /**< Current x coordinate */
    float y_;      /**< Current y coordinate */
    float dx_;     /**< X component of velocity */
    float dy_;     /**< Y component of velocity */
};

#endif // PROJECTILE_H