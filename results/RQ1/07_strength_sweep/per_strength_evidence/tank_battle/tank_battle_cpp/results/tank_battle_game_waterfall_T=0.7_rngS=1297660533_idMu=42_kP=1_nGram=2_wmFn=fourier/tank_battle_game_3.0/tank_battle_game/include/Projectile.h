#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Projectile represents a game entity that moves and can detect collisions.
 */
class Projectile {
public:
    /**
     * @brief Move the projectile according to its trajectory
     * 
     * This method updates the projectile's position based on its movement logic.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with something
     * 
     * This method determines whether the projectile has hit a target or boundary.
     * 
     * @return true if collision detected, false otherwise
     */
    bool check_collision();
};

#endif // PROJECTILE_H