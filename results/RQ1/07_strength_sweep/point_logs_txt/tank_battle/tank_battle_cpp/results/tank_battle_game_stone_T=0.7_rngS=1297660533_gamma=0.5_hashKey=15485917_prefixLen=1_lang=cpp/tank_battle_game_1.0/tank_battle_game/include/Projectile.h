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
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     * @param vel_x Velocity in x direction
     * @param vel_y Velocity in y direction
     */
    Projectile(int x, int y, int vel_x, int vel_y);

    /**
     * @brief Destroy the Projectile object.
     */
    ~Projectile();

    /**
     * @brief Move the projectile based on its velocity.
     * 
     * Updates the projectile's position according to its current velocity.
     */
    void move();

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if the projectile has collided with a target.
     * 
     * @param target_x X coordinate of the target
     * @param target_y Y coordinate of the target
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(int target_x, int target_y) const;

private:
    // Projectile's current position
    std::pair<int, int> position_;
    
    // Projectile's velocity
    std::pair<int, int> velocity_;
};

#endif // PROJECTILE_H