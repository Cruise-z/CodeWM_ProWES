#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the origin.
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile object at specified coordinates.
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param vx X-component of the projectile's velocity
     * @param vy Y-component of the projectile's velocity
     */
    Projectile(float x, float y, float vx, float vy);

    /**
     * @brief Moves the projectile based on its velocity.
     * 
     * This method updates the projectile's position according to its velocity.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with another projectile.
     * 
     * @param other The other projectile to check collision with
     * @return true if the projectiles intersect, false otherwise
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
    float x_;      ///< Current x-coordinate of the projectile
    float y_;      ///< Current y-coordinate of the projectile
    float vx_;     ///< X-component of the projectile's velocity
    float vy_;     ///< Y-component of the projectile's velocity
};

#endif // PROJECTILE_H