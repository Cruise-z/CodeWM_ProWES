#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to control the
 * projectile's actions within the game world.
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
     * @brief Move the projectile in the game world
     * 
     * This method updates the projectile's position based on its current
     * velocity and direction. It's called during each frame of the game loop.
     */
    void move();

    /**
     * @brief Check for collisions with other game entities
     * 
     * This method determines whether the projectile has collided with
     * any obstacles or targets in the game world. It's typically called
     * during each frame of the game loop.
     * 
     * @return bool True if a collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H