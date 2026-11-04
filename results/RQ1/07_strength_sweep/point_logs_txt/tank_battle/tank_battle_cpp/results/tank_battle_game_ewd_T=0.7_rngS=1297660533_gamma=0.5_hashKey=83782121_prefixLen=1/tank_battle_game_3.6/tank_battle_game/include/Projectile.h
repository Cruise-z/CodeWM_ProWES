#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement mechanics and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default properties such as position and velocity.
     */
    Projectile();

    /**
     * @brief Moves the projectile based on its current velocity.
     * 
     * Updates the projectile's position according to its velocity vector.
     */
    void move();

    /**
     * @brief Checks for collision with other game objects.
     * 
     * Determines whether the projectile has collided with another object,
     * such as a tank or an obstacle.
     * 
     * @return true if a collision has occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile properties would typically be defined here
    // For this minimal implementation, we'll keep it simple
    int x_position_;
    int y_position_;
    int x_velocity_;
    int y_velocity_;
    bool active_;  // Whether the projectile is currently in play
};

#endif // PROJECTILE_H