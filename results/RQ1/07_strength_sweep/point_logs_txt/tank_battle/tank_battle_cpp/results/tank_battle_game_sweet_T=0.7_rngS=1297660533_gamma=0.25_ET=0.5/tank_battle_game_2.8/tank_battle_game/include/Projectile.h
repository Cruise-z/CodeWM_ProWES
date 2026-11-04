#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the origin with zero velocity.
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile object at the specified position with specified velocity.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param vx The x-component of the projectile's velocity
     * @param vy The y-component of the projectile's velocity
     */
    Projectile(float x, float y, float vx, float vy);

    /**
     * @brief Moves the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with another projectile.
     * 
     * @param other The other projectile to check collision with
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
    float x_;   ///< The x-coordinate of the projectile
    float y_;   ///< The y-coordinate of the projectile
    float vx_;  ///< The x-component of the projectile's velocity
    float vy_;  ///< The y-component of the projectile's velocity
};

#endif // PROJECTILE_H