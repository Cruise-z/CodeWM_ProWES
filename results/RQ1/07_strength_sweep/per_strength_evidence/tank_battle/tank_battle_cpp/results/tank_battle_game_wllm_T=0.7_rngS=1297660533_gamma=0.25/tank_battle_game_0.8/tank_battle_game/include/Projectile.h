#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior of a projectile, including
 * movement and collision detection with tanks.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile instance at the specified position.
     * 
     * @param x The initial x-coordinate of the projectile
     * @param y The initial y-coordinate of the projectile
     */
    Projectile(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the projectile by a fixed amount.
     * 
     * Updates the projectile's position based on its current velocity.
     */
    void move();

    /**
     * @brief Checks if the projectile collides with a given tank.
     * 
     * @param tank The tank to check collision against
     * @return true if collision occurs, false otherwise
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate
     */
    float get_y() const;

private:
    float x_;  ///< The current x-coordinate of the projectile
    float y_;  ///< The current y-coordinate of the projectile
    float velocity_x_;  ///< The x-component of the projectile's velocity
    float velocity_y_;  ///< The y-component of the projectile's velocity
};

#endif // PROJECTILE_H