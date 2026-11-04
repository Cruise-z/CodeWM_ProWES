#ifndef PROJECTILE_H
#define PROJECTILE_H

class Tank;

/**
 * @brief Represents a projectile entity in the game.
 * This class encapsulates the behavior of a projectile including movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Constructs a new Projectile object at the specified position and velocity.
     * 
     * @param x The initial x-coordinate of the projectile.
     * @param y The initial y-coordinate of the projectile.
     * @param dx The change in x-coordinate per movement.
     * @param dy The change in y-coordinate per movement.
     */
    Projectile(float x = 0.0f, float y = 0.0f, float dx = 0.0f, float dy = 0.0f);

    /**
     * @brief Moves the projectile by its velocity.
     */
    void move();

    /**
     * @brief Checks if this projectile collides with a given tank.
     * 
     * @param tank The tank to check collision against.
     * @return true if collision occurs, false otherwise.
     */
    bool check_collision(const Tank& tank) const;

    /**
     * @brief Gets the current x-coordinate of the projectile.
     * 
     * @return The x-coordinate.
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the projectile.
     * 
     * @return The y-coordinate.
     */
    float get_y() const;

private:
    float x_;     ///< The x-coordinate of the projectile.
    float y_;     ///< The y-coordinate of the projectile.
    float dx_;    ///< The change in x-coordinate per movement.
    float dy_;    ///< The change in y-coordinate per movement.
    static constexpr float kRadius_ = 1.0f;  ///< Collision radius of the projectile.
};

#endif // PROJECTILE_H