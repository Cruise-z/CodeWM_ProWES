#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"

/**
 * @brief Represents a projectile fired by a tank.
 * 
 * The Projectile class represents a game entity that moves across the battlefield
 * after being fired by a tank. It handles movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at origin (0, 0).
     */
    Projectile();

    /**
     * @brief Construct a new Projectile object at specified position.
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return Position Current position of the projectile
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile has collided with a target at given coordinates.
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true If the projectile has collided with the target
     * @return false If the projectile has not collided with the target
     */
    bool check_collision(int target_x, int target_y) const;

private:
    Position position_;  //!< Current position of the projectile
};

#endif // PROJECTILE_H