#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and properties of a projectile,
 * including its position, movement, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the origin (0, 0) with zero velocity.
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
     * 
     * Updates the projectile's position based on its current velocity.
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
    float x_; /**< The x-coordinate of the projectile's position */
    float y_; /**< The y-coordinate of the projectile's position */
    float dx_; /**< The change in x-coordinate per move */
    float dy_; /**< The change in y-coordinate per move */
};

#endif // PROJECTILE_H