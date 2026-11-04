#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile,
 * including movement and collision detection. It manages its own
 * state and provides methods to interact with the game world.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default properties such as position,
     * velocity, and damage.
     */
    Projectile();

    /**
     * @brief Moves the projectile based on its current velocity.
     * 
     * This method updates the projectile's position based on its current
     * velocity. It performs boundary checks to ensure the projectile
     * stays within the game area.
     */
    void move();

    /**
     * @brief Checks for collisions with other game entities.
     * 
     * This method determines whether the projectile has collided with
     * any obstacles or targets. It updates the projectile's state
     * accordingly (e.g., marking it for removal if it hits something).
     * 
     * @return True if a collision occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile properties would be defined here
    // For example: position, velocity, damage, etc.
    int x_position_;
    int y_position_;
    int x_velocity_;
    int y_velocity_;
    int damage_;
    bool active_;  // Whether the projectile is still in play
};

#endif // PROJECTILE_H