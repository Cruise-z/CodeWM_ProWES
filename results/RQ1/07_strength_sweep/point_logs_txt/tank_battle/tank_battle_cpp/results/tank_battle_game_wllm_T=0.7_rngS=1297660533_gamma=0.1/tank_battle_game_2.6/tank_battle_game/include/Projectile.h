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
     * @brief Constructs a new Projectile instance at position (0, 0) with zero velocity.
     */
    Projectile();

    /**
     * @brief Constructs a new Projectile instance at the specified position with specified velocity.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param vx The x-component of the projectile's velocity.
     * @param vy The y-component of the projectile's velocity.
     */
    Projectile(float x, float y, float vx, float vy);

    /**
     * @brief Moves the projectile according to its velocity.
     * 
     * This method updates the projectile's position based on its current velocity.
     */
    void move();

    /**
     * @brief Checks for collision with another projectile.
     * 
     * This method determines if this projectile has collided with another projectile
     * based on their positions.
     * 
     * @param other The other projectile to check collision against.
     * @return true if the projectiles have collided, false otherwise.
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
    float x_;       ///< The current x-coordinate of the projectile.
    float y_;       ///< The current y-coordinate of the projectile.
    float vx_;      ///< The x-component of the projectile's velocity.
    float vy_;      ///< The y-component of the projectile's velocity.
};

#endif // PROJECTILE_H