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
     * @brief Checks for collision with targets.
     * 
     * Determines if the projectile has collided with a target.
     * @return true if collision occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile position and state variables can be added here
    // For now, keeping it simple as per the interface design
};

#endif // PROJECTILE_H