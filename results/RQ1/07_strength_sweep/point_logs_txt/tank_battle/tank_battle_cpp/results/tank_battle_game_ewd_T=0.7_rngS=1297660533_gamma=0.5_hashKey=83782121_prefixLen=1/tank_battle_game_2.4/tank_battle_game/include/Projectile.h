#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It provides methods to update the
 * projectile's state and determine if it has collided with other game objects.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default properties such as position
     * and velocity. The projectile starts in a deactivated state.
     */
    Projectile();

    /**
     * @brief Moves the projectile according to its current velocity.
     * 
     * Updates the projectile's position based on its velocity vector.
     * This method should be called regularly during the game loop to
     * simulate continuous movement.
     */
    void move();

    /**
     * @brief Checks if the projectile has collided with any game object.
     * 
     * Determines whether the projectile's current position intersects
     * with any other game object such as a tank or obstacle.
     * 
     * @return true if a collision has occurred, false otherwise.
     */
    bool check_collision();

private:
    // Projectile properties would typically be defined here
    // For now, we'll keep it minimal as per the design
    double x_;      ///< X coordinate of the projectile's position
    double y_;      ///< Y coordinate of the projectile's position
    double vx_;     ///< X component of the projectile's velocity
    double vy_;     ///< Y component of the projectile's velocity
    bool active_;   ///< Flag indicating if the projectile is currently active
};

#endif // PROJECTILE_H