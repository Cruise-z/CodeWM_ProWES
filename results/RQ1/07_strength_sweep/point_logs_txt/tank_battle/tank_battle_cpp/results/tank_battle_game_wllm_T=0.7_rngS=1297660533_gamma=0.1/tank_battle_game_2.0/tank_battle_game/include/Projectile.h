#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * its movement and collision detection capabilities. It maintains the projectile's
 * position, velocity, and size.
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
     * @brief Constructs a new Projectile instance at a specified position with velocity.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param vel_x The x-component of the projectile's velocity.
     * @param vel_y The y-component of the projectile's velocity.
     */
    Projectile(float x, float y, float vel_x, float vel_y);

    /**
     * @brief Moves the projectile based on its velocity.
     * 
     * Updates the projectile's position according to its current velocity.
     */
    void move();

    /**
     * @brief Checks for collision with another projectile.
     * 
     * Determines whether this projectile collides with another projectile
     * based on their positions.
     * 
     * @param other The other projectile to check collision against.
     * @return True if the projectiles collide, false otherwise.
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile.
     */
    float get_y() const;

private:
    float x_;         ///< The x-coordinate of the projectile's position.
    float y_;         ///< The y-coordinate of the projectile's position.
    float vel_x_;     ///< The x-component of the projectile's velocity.
    float vel_y_;     ///< The y-component of the projectile's velocity.
    static constexpr float kCollisionRadius_ = 0.5f;  ///< Collision detection radius.
};

#endif // PROJECTILE_H