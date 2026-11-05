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
     * to its current coordinates.
     */
    void move();

    /**
     * @brief Checks for collision with another projectile.
     * 
     * Determines if this projectile intersects with another projectile
     * based on their positions.
     * 
     * @param other The other projectile to check collision against
     * @return true if the projectiles collide, false otherwise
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

private:
    float x_;         ///< Current x-coordinate of the projectile
    float y_;         ///< Current y-coordinate of the projectile
    float vx_;        ///< Velocity in x-direction
    float vy_;        ///< Velocity in y-direction
    static constexpr float kCollisionRadius_ = 0.5f; ///< Collision detection radius
};

#endif // PROJECTILE_H