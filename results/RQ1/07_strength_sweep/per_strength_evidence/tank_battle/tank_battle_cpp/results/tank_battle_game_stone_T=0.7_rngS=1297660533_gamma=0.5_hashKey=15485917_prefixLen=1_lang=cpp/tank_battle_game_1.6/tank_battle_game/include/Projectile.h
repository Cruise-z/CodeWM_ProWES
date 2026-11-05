/*
 * Projectile.h
 * 
 * This header file declares the Projectile class which represents a projectile entity
 * in the TankGame application.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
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
     * @brief Move the projectile
     * 
     * This method handles the logic for moving the projectile within the game world.
     */
    void move();

    /**
     * @brief Check for collisions with other game objects
     * 
     * This method handles the logic for detecting collisions between the projectile
     * and other entities in the game world.
     */
    void check_collision();
};

#endif // PROJECTILE_H