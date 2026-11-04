/*
 * Projectile.h
 *
 * This header file defines the Projectile class which represents a projectile
 * entity in the TankGame. It encapsulates the behavior of projectile movement
 * and collision detection.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * Projectile class
 *
 * This class represents a projectile entity in the game. It handles projectile
 * movement and collision detection functionality.
 */
class Projectile {
public:
    /**
     * Constructor for Projectile
     */
    Projectile();

    /**
     * Destructor for Projectile
     */
    ~Projectile();

    /**
     * Moves the projectile
     *
     * This method updates the projectile's position based on its current
     * velocity and direction.
     */
    void move();

    /**
     * Checks for collisions
     *
     * This method determines if the projectile has collided with any game
     * entities or boundaries.
     */
    void check_collision();
};

#endif // PROJECTILE_H