#ifndef PROJECTILE_H
#define PROJECTILE_H

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile including
 * movement and collision detection. It tracks the projectile's position,
 * velocity, and handles interactions with other game entities.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position and velocity.
     * 
     * @param x Initial x-coordinate of the projectile
     * @param y Initial y-coordinate of the projectile
     * @param dx X-component of the projectile's velocity
     * @param dy Y-component of the projectile's velocity
     */
    Projectile(float x = 0.0f, float y = 0.0f, float dx = 1.0f, float dy = 0.0f);

    /**
     * @brief Moves the projectile based on its velocity.
     * 
     * Updates the projectile's position by adding its velocity components
     * to its current coordinates.
     */
    void move();

    /**
     * @brief Checks for collision with a tank.
     * 
     * Determines if this projectile has collided with the specified tank
     * based on their positions and assumed collision radii.
     * 
     * @param tank Reference to the tank to check collision against
     * @return true if collision detected, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return Current x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return Current y-coordinate
     */
    float get_y() const;

    /**
     * @brief Gets the x-component of the projectile's velocity.
     * 
     * @return X-component of velocity
     */
    float get_dx() const;

    /**
     * @brief Gets the y-component of the projectile's velocity.
     * 
     * @return Y-component of velocity
     */
    float get_dy() const;

private:
    float x_; ///< Current x-coordinate of the projectile
    float y_; ///< Current y-coordinate of the projectile
    float dx_; ///< X-component of velocity
    float dy_; ///< Y-component of velocity
};

#endif // PROJECTILE_H