#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection. It provides methods to update the projectile's
 * position and check for collisions with other game entities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance.
     * 
     * Initializes the projectile with default properties such as position,
     * velocity, and lifetime.
     */
    Projectile();

    /**
     * @brief Moves the projectile forward based on its velocity.
     * 
     * Updates the projectile's position based on its current velocity.
     * This method should be called each frame to update the projectile's location.
     */
    void move();

    /**
     * @brief Checks for collision with another game entity.
     * 
     * Determines whether the projectile has collided with a target entity.
     * This method should be called each frame to detect collisions.
     * 
     * @param target_x X coordinate of the target entity
     * @param target_y Y coordinate of the target entity
     * @param target_radius Radius of the target entity for collision detection
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(float target_x, float target_y, float target_radius);

private:
    // Projectile properties
    float x_;           ///< X coordinate of the projectile's position
    float y_;           ///< Y coordinate of the projectile's position
    float velocity_x_;  ///< X component of the projectile's velocity
    float velocity_y_;  ///< Y component of the projectile's velocity
    float radius_;      ///< Radius of the projectile for collision detection
    int lifetime_;      ///< Remaining lifetime of the projectile in frames
};

#endif // PROJECTILE_H