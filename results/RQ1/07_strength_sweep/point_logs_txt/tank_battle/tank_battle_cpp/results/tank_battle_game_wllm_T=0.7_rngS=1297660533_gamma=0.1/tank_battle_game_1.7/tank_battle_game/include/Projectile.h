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
     * @brief Constructs a new Projectile instance at position (0, 0) with velocity (0, 0).
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile instance at the specified position with specified velocity.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     * @param dx The change in x-coordinate per move
     * @param dy The change in y-coordinate per move
     */
    Projectile(float x, float y, float dx, float dy);

    /**
     * @brief Moves the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with another projectile.
     * 
     * @param other The other projectile to check collision with
     * @return true if the projectiles are at the same position, false otherwise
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
    float x_;  ///< The x-coordinate of the projectile
    float y_;  ///< The y-coordinate of the projectile
    float dx_; ///< The change in x-coordinate per move
    float dy_; ///< The change in y-coordinate per move
};

#endif // PROJECTILE_H