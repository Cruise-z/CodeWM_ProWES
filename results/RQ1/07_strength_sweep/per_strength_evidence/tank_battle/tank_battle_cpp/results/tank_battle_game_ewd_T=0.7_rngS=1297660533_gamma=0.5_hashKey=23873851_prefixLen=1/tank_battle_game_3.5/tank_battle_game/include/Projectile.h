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
 * movement and collision detection functionalities.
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
     * Move the projectile
     *
     * This method updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * Check for collision
     *
     * This method determines if the projectile has collided with any game objects.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H