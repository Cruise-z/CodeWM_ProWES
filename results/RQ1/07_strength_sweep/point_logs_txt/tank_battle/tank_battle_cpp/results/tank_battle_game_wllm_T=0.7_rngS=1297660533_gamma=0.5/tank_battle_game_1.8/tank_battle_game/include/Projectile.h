#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"

/**
 * @brief Projectile entity class representing a fired projectile
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile forward
     * 
     * This method updates the projectile's position based on its current velocity.
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Point2D Current position of the projectile
     */
    Point2D get_position() const;

    /**
     * @brief Check if the projectile has collided with a target
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true if collision occurred
     * @return false if no collision occurred
     */
    bool check_collision(float target_x, float target_y) const;

private:
    Point2D position_;  ///< Current position of the projectile
    float velocity_y_;  ///< Vertical velocity of the projectile (assumed constant upward movement)
};

#endif // PROJECTILE_H