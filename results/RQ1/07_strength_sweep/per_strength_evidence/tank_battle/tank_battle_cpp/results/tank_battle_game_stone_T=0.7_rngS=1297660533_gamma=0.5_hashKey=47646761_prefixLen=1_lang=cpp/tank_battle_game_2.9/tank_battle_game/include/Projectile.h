#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to control the
 * projectile's actions within the game environment.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default properties and state.
     */
    Projectile();

    /**
     * @brief Moves the projectile in the game environment.
     * 
     * Implements the logic for moving the projectile, potentially changing
     * its position based on velocity and game rules.
     */
    void move();

    /**
     * @brief Checks for collisions with other game objects.
     * 
     * Implements the logic for detecting collisions between the projectile
     * and other entities in the game world.
     */
    void check_collision();

private:
    // Projectile properties can be added here if needed
    // For example: position, velocity, damage, etc.
};

#endif // PROJECTILE_H