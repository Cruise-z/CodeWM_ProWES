#ifndef PROJECTILE_H
#define PROJECTILE_H

#include "Tank.h"

/**
 * @brief Forward declaration of Point structure.
 */
struct Point;

/**
 * @brief Projectile entity class representing bullets fired by the tank.
 * 
 * The Projectile class handles the movement and collision detection of projectiles
 * in the game. It maintains its position and can update its state over time.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at origin (0, 0).
     */
    Projectile();

    /**
     * @brief Moves the projectile to a new position.
     * 
     * @param x New X coordinate
     * @param y New Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the projectile.
     * 
     * @return Current position as a Point structure
     */
    Point get_position() const;

    /**
     * @brief Checks for collision with another object.
     * 
     * @param other_position Position to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(const Point& other_position) const;

private:
    Point position_;  ///< Current position of the projectile
};

#endif // PROJECTILE_H