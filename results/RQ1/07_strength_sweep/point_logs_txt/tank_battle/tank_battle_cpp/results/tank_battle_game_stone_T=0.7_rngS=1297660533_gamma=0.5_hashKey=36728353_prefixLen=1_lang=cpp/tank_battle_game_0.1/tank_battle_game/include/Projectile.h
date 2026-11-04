#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     */
    Projectile();

    /**
     * @brief Moves the projectile.
     * 
     * Implements the projectile's movement logic.
     */
    void move();

    /**
     * @brief Checks for collision with obstacles or targets.
     * 
     * Determines whether the projectile has collided with anything.
     * 
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile position and state variables could be added here
    // For now, keeping it simple as per the design
};

#endif // PROJECTILE_H