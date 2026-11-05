#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game projectile entity with position and movement capability.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity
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
     * @brief Check if the projectile collides with a tank
     * @param tank Reference to the tank to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    float x_;     //!< Current x coordinate
    float y_;     //!< Current y coordinate
    float dx_;    //!< Velocity in x direction
    float dy_;    //!< Velocity in y direction
};

#endif // PROJECTILE_H