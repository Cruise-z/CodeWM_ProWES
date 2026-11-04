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
     * Move the projectile
     * 
     * This method handles the projectile's movement logic.
     */
    void move();

    /**
     * Check for collision with other entities
     * 
     * This method determines if the projectile has collided with anything.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H