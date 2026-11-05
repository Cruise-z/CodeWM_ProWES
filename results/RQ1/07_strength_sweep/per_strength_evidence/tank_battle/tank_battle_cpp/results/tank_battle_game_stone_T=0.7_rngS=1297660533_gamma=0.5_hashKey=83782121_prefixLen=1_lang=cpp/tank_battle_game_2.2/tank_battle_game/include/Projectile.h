#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to manage the
 * projectile's lifecycle within the game world.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object
     * 
     * Initializes the projectile with default properties such as position,
     * direction, and velocity. The projectile is initially inactive.
     */
    Projectile();

    /**
     * @brief Moves the projectile forward
     * 
     * Updates the projectile's position based on its current direction
     * and speed. This method should be called regularly during the game
     * loop to simulate continuous movement.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with something
     * 
     * Determines whether the projectile has collided with an obstacle
     * or target. Returns true if a collision has occurred, false otherwise.
     * 
     * @return bool True if collision detected, false otherwise
     */
    bool check_collision();

private:
    // Projectile properties would typically be defined here
    // For this implementation, we'll keep it minimal as per the design
    int x_position_;    ///< X coordinate of the projectile's position
    int y_position_;    ///< Y coordinate of the projectile's position
    int direction_;     ///< Direction the projectile is traveling (in degrees)
    int speed_;         ///< Movement speed of the projectile
    bool active_;       ///< Flag indicating if the projectile is currently active
};

#endif // PROJECTILE_H