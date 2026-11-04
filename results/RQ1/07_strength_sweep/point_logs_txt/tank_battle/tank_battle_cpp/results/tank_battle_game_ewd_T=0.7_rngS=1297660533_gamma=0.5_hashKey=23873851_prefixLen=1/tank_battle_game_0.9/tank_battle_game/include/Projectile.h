#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement dynamics and collision detection mechanisms.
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
     * @brief Move the projectile in its current trajectory
     * 
     * This method updates the projectile's position based on its velocity
     * and direction. It handles basic movement logic within the game world.
     */
    void move();

    /**
     * @brief Check for collisions with other game objects
     * 
     * This method determines whether the projectile has collided with
     * any other entities in the game world, such as tanks or obstacles.
     * Collision detection logic is implemented here.
     */
    void check_collision();
};

#endif // PROJECTILE_H