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
     * @param dx Velocity in x direction
     * @param dy Velocity in y direction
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
     * @brief Check if the projectile collides with another object.
     * 
     * @param other_x X coordinate of the other object
     * @param other_y Y coordinate of the other object
     * @param radius Radius of the other object
     * @return true if collision occurred, false otherwise
     */
    bool check_collision(int other_x, int other_y, int radius) const;

    /**
     * @brief Get the current position of the projectile.
     * 
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

private:
    // Projectile's current position
    std::pair<int, int> position_;
    
    // Projectile's velocity
    std::pair<int, int> velocity_;
};

#endif // PROJECTILE_H