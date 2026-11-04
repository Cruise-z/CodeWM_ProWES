/*
 * Projectile.h
 * 
 * This header file declares the Projectile class which represents a projectile entity in the game.
 * The projectile moves and checks for collisions with other game objects.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * Projectile class
 * 
 * This class represents a projectile entity in the game. It handles projectile movement
 * and collision detection logic.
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
     * This method updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * Checks for collisions with other game objects
     * 
     * This method determines if the projectile has collided with any other objects
     * in the game world.
     */
    void check_collision();
};

#endif // PROJECTILE_H