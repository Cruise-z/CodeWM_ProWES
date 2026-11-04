#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including movement dynamics and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the origin.
     * 
     * Initializes the projectile at position (0, 0) with zero velocity.
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile instance at specified position and velocity.
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param vx Velocity in x-direction
     * @param vy Velocity in y-direction
     */
    Projectile(float x, float y, float vx, float vy);

    /**
     * @brief Moves the projectile based on its velocity.
     * 
     * Updates the projectile's position by adding its velocity components
     * to its current coordinates. This method should be called regularly
     * to update the projectile's position during gameplay.
     */
    void move();

    /**
     * @brief Checks for collision with another projectile.
     * 
     * Determines whether this projectile has collided with another projectile
     * by checking if their positions are close enough.
     * 
     * @param other Reference to the other projectile to check against
     * @return true if collision detected, false otherwise
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile's position
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile's position
     */
    float get_y() const;

    /**
     * @brief Gets the velocity in x-direction.
     * 
     * @return The x-component of the projectile's velocity
     */
    float get_vx() const;

    /**
     * @brief Gets the velocity in y-direction.
     * 
     * @return The y-component of the projectile's velocity
     */
    float get_vy() const;

private:
    float x_;           ///< Current x-coordinate of the projectile
    float y_;           ///< Current y-coordinate of the projectile
    float vx_;          ///< Velocity in x-direction
    float vy_;          ///< Velocity in y-direction
    static constexpr float kCollisionThreshold = 0.1f; ///< Threshold for collision detection
};

#endif // PROJECTILE_H