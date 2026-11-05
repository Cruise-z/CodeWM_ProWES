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
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default position and state.
     */
    Projectile();

    /**
     * @brief Moves the projectile in the game world.
     * 
     * This method handles the projectile's movement logic, updating its position
     * based on game rules and constraints.
     */
    void move();

    /**
     * @brief Checks for collisions with other game entities.
     * 
     * This method determines whether the projectile has collided with
     * any obstacles or targets in the game world.
     * 
     * @return true if a collision occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile position and state variables would typically be here
    // For this minimal implementation, we'll keep it simple
};

#endif // PROJECTILE_H