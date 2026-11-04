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
     * @brief Checks for collision with other game objects.
     * 
     * Determines if the projectile has collided with anything.
     * 
     * @return true if collision occurred, false otherwise
     */
    bool check_collision();

private:
    // Projectile properties can be added here if needed
    // For now, keeping it simple as per the design
};

#endif // PROJECTILE_H