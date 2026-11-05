/*
 * Projectile.h
 * 
 * This header file declares the Projectile class which represents a projectile entity in the game.
 * It encapsulates the projectile's movement and collision detection behavior.
 */

#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * Projectile class
 * 
 * This class represents a projectile entity in the game.
 * It handles projectile movement and collision detection functionality.
 */
class Projectile {
public:
    /**
     * Constructor for Projectile
     * Initializes the projectile with default properties
     */
    Projectile();
    
    /**
     * Destructor for Projectile
     */
    ~Projectile();
    
    /**
     * Move method
     * Moves the projectile in its current direction
     */
    void move();
    
    /**
     * Check collision method
     * Checks if the projectile has collided with any object
     * 
     * @return bool true if collision detected, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H