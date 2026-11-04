#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     * @param vel_x Velocity in x direction
     * @param vel_y Velocity in y direction
     */
    Projectile(int x = 0, int y = 0, int vel_x = 0, int vel_y = 0);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @return True if collision occurred, false otherwise
     */
    bool check_collision();

    /**
     * @brief Get the current x coordinate of the projectile
     * 
     * @return Current x coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y coordinate of the projectile
     * 
     * @return Current y coordinate
     */
    int get_y() const;

private:
    int x_;       ///< Current x coordinate
    int y_;       ///< Current y coordinate
    int vel_x_;   ///< Velocity in x direction
    int vel_y_;   ///< Velocity in y direction
    bool collided_; ///< Flag indicating if collision occurred
};

#endif // PROJECTILE_H