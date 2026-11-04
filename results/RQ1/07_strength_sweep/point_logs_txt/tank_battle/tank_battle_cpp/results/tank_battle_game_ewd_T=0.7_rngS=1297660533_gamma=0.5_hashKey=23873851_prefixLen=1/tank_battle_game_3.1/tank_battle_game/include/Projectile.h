/*
 * Projectile.h
 * 
 * This header file declares the Projectile class which represents a projectile entity in the game.
 * The projectile moves and checks for collisions with other entities.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * Projectile class
 * 
 * This class represents a projectile entity in the game. It handles projectile movement and collision detection.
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
     * Check for collisions
     * 
     * This method checks if the projectile has collided with any other entity.
     * Returns true if a collision occurred, false otherwise.
     */
    bool check_collision();
};

#endif // PROJECTILE_H