#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"

/**
 * @brief Represents a projectile entity in the game
 * 
 * This class encapsulates the behavior of a projectile including movement
 * and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at origin (0, 0)
     */
    Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the projectile
     * 
     * @return Position The current position
     */
    Position get_position() const;

    /**
     * @brief Check if the projectile collides with a given position
     * 
     * @param pos The position to check collision against
     * @return true If there is a collision
     * @return false If there is no collision
     */
    bool check_collision(const Position& pos) const;

private:
    Position position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H