#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Projectile entity representing a game projectile with movement and collision detection
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object with default position (0, 0)
     */
    Projectile();

    /**
     * @brief Set the position of the projectile
     * @param x X coordinate
     * @param y Y coordinate
     */
    void set_position(int x, int y);

    /**
     * @brief Get the current position of the projectile
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Move the projectile in a given direction
     * @param dx Change in X coordinate
     * @param dy Change in Y coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Check if this projectile collides with another tank
     * @param other_tank The tank to check collision against
     * @return True if collision detected, false otherwise
     */
    bool check_collision(const class Tank& other_tank) const;

private:
    std::pair<int, int> position_;
};

#endif // PROJECTILE_H