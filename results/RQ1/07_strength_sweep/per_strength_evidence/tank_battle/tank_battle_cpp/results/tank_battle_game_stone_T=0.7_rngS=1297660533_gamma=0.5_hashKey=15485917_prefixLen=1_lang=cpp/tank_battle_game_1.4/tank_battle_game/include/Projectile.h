#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 * 
 * The Projectile class encapsulates the behavior and state of a projectile,
 * including its position, velocity, and collision detection capabilities.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object.
     * 
     * @param x The initial x-coordinate
     * @param y The initial y-coordinate
     * @param dx The velocity in x-direction
     * @param dy The velocity in y-direction
     */
    Projectile(int x, int y, int dx, int dy);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile according to its velocity.
     */
    void move();

    /**
     * @brief Check if the projectile has collided with a target.
     * 
     * @param target_x The x-coordinate of the target
     * @param target_y The y-coordinate of the target
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return A pair representing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

private:
    int x_; ///< Current x-coordinate of the projectile
    int y_; ///< Current y-coordinate of the projectile
    int dx_; ///< Velocity in x-direction
    int dy_; ///< Velocity in y-direction
};

#endif // PROJECTILE_H