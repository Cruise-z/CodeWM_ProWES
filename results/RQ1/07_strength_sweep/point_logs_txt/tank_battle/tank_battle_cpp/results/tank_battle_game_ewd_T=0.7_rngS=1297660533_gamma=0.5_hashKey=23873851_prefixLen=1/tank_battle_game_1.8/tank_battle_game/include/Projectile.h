#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior and state of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     * @param vel_x Velocity in x-direction
     * @param vel_y Velocity in y-direction
     */
    Projectile(int x, int y, int vel_x, int vel_y);

    /**
     * @brief Move the projectile based on its velocity
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x X-coordinate of the target
     * @param target_y Y-coordinate of the target
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision(int target_x, int target_y);

    /**
     * @brief Get the current x-coordinate of the projectile
     * 
     * @return int Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile
     * 
     * @return int Current y-coordinate
     */
    int get_y() const;

private:
    int x_;      ///< Current x-coordinate of the projectile
    int y_;      ///< Current y-coordinate of the projectile
    int vel_x_;  ///< Velocity in x-direction
    int vel_y_;  ///< Velocity in y-direction
};

#endif // PROJECTILE_H