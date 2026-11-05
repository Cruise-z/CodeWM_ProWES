/*
 * Projectile.h
 *
 * This header file declares the Projectile class, which represents a projectile
 * entity in the TankGame. It encapsulates the behavior of projectile movement
 * and collision detection.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"

/**
 * @brief Represents a projectile entity in the game
 *
 * This class encapsulates the properties and behaviors of a projectile,
 * including its position, trajectory, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param target_x Target x-coordinate for the projectile
     * @param target_y Target y-coordinate for the projectile
     */
    Projectile(int x, int y, int target_x, int target_y);

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile along its trajectory
     */
    void move();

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

    /**
     * @brief Check if the projectile has collided with a target tank
     * 
     * @param target Tank to check collision against
     * @return true If collision occurred
     * @return false If no collision occurred
     */
    bool check_collision(const Tank& target) const;

private:
    int x_;           ///< Current x-coordinate of the projectile
    int y_;           ///< Current y-coordinate of the projectile
    int target_x_;    ///< Target x-coordinate for the projectile
    int target_y_;    ///< Target y-coordinate for the projectile
    int speed_;       ///< Speed of the projectile movement
};

#endif // PROJECTILE_H