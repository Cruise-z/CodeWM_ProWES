#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object.
     */
    Projectile();

    /**
     * @brief Moves the projectile.
     * 
     * This method implements the projectile's movement logic.
     */
    void move();

    /**
     * @brief Checks for collisions with other game objects.
     * 
     * This method handles collision detection for the projectile.
     */
    void check_collision();

private:
    // Projectile properties can be added here if needed
    // For example: position, velocity, damage, etc.
};

#endif // PROJECTILE_H