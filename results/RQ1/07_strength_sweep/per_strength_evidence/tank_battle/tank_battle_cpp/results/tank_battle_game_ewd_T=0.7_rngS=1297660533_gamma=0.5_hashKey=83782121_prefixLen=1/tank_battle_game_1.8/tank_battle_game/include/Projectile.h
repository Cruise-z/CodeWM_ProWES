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
     * @brief Construct a new Projectile object
     */
    Projectile();

    /**
     * @brief Destroy the Projectile object
     */
    ~Projectile();

    /**
     * @brief Move the projectile
     * 
     * This method updates the projectile's position based on its current
     * velocity and direction. The actual implementation depends on game rules.
     */
    void move();

    /**
     * @brief Check for collision with other entities
     * 
     * This method determines whether the projectile has collided with
     * another entity (such as a tank). Collision detection logic is
     * implemented within this method.
     * 
     * @return true if a collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H