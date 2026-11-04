/*
 * Projectile.h
 *
 * This header file defines the Projectile class which represents a projectile
 * entity in the TankGame. It handles projectile movement and collision detection.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * Projectile class
 *
 * This class represents a projectile entity in the game. It encapsulates the
 * behaviors related to projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * Constructor for Projectile
     *
     * Initializes the projectile with default position, velocity, and state.
     */
    Projectile();

    /**
     * Destructor for Projectile
     *
     * Cleans up any resources used by the projectile.
     */
    ~Projectile();

    /**
     * Move the projectile
     *
     * This method updates the projectile's position based on its current
     * velocity and direction. Implementation details are left to the concrete implementation.
     */
    void move();

    /**
     * Check for collisions
     *
     * This method detects if the projectile has collided with any game objects
     * such as tanks or obstacles. Implementation details are left to the concrete implementation.
     */
    void check_collision();
};

#endif // PROJECTILE_H