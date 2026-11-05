#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection. It maintains the projectile's position
 * and velocity.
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
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param vel_x The x-component of the projectile's velocity
     * @param vel_y The y-component of the projectile's velocity
     */
    Projectile(float x, float y, float vel_x, float vel_y);

    /**
     * @brief Moves the projectile based on its current velocity.
     * 
     * Updates the projectile's position by adding its velocity components
     * to its current coordinates.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with another projectile.
     * 
     * Two projectiles are considered to collide if they occupy the same position.
     * 
     * @param other The other projectile to check collision against
     * @return true if the projectiles collide, false otherwise
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate of the projectile
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate of the projectile
     */
    float get_y() const;

private:
    float x_;       ///< The x-coordinate of the projectile's position
    float y_;       ///< The y-coordinate of the projectile's position
    float vel_x_;   ///< The x-component of the projectile's velocity
    float vel_y_;   ///< The y-component of the projectile's velocity
};

#endif // PROJECTILE_H