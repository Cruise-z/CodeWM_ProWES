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
     * Move the projectile
     * This method handles the projectile's movement logic
     */
    void move();

    /**
     * Check for collisions
     * This method handles collision detection logic
     */
    void check_collision();
};

#endif // PROJECTILE_H