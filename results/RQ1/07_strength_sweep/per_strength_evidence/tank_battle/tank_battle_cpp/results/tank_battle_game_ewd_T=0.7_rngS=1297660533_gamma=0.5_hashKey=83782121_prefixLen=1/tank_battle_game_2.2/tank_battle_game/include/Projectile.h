#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile to a new position
     * 
     * This method updates the projectile's position based on its current direction and speed.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with something
     * 
     * This method determines whether the projectile has collided with an obstacle or target.
     * 
     * @return true if a collision occurred
     * @return false if no collision occurred
     */
    bool check_collision();
};

#endif // PROJECTILE_H