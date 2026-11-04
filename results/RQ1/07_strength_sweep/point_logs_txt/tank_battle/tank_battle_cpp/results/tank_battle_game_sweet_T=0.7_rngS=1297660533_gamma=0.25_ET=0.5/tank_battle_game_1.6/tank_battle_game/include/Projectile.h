#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * its movement and collision detection. It maintains the projectile's position
 * and velocity.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the origin.
     * 
     * Initializes the projectile at position (0, 0) with no initial velocity.
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile instance at a specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param vx The x-component of the projectile's velocity
     * @param vy The y-component of the projectile's velocity
     */
    Projectile(float x, float y, float vx, float vy);

    /**
     * @brief Moves the projectile according to its current velocity.
     * 
     * Updates the projectile's position based on its velocity. This method should
     * be called each frame to animate the projectile's movement.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with another projectile.
     * 
     * @param other The other projectile to check collision against
     * @return true if the projectiles occupy the same position, false otherwise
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
    float x_;      ///< The x-coordinate of the projectile's position
    float y_;      ///< The y-coordinate of the projectile's position
    float vx_;     ///< The x-component of the projectile's velocity
    float vy_;     ///< The y-component of the projectile's velocity
};

#endif // PROJECTILE_H