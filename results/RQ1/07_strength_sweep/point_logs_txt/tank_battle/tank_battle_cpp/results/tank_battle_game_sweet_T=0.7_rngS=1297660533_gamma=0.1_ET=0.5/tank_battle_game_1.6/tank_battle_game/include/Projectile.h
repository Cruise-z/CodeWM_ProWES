#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at default position (0, 0) with default velocity (0, 0).
     */
    Projectile();

    /**
     * @brief Construct a new Projectile object at specified position with specified velocity.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param vel_x The x-component of the projectile's velocity
     * @param vel_y The y-component of the projectile's velocity
     */
    Projectile(float x, float y, float vel_x, float vel_y);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile one step based on its velocity.
     * 
     * This method updates the projectile's position based on its velocity.
     */
    void move();

    /**
     * @brief Check if this projectile collides with another projectile.
     * 
     * @param other The other projectile to check collision with
     * @return true if the projectiles collide, false otherwise
     */
    bool check_collision(const Projectile& other) const;

    /**
     * @brief Get the current x-coordinate of the projectile.
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the projectile.
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    float x_;       ///< The current x-coordinate of the projectile
    float y_;       ///< The current y-coordinate of the projectile
    float vel_x_;   ///< The x-component of the projectile's velocity
    float vel_y_;   ///< The y-component of the projectile's velocity
};

#endif // PROJECTILE_H