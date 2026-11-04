#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * Projectile class
 * 
 * This class represents a projectile entity in the game.
 * It encapsulates the behavior of projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * Default constructor for Projectile
     */
    Projectile();

    /**
     * Default destructor for Projectile
     */
    ~Projectile();

    /**
     * Moves the projectile
     * 
     * This method implements the projectile's movement logic.
     */
    void move();

    /**
     * Checks for collision with other objects
     * 
     * This method implements the projectile's collision detection logic.
     */
    void check_collision();
};

#endif // PROJECTILE_H