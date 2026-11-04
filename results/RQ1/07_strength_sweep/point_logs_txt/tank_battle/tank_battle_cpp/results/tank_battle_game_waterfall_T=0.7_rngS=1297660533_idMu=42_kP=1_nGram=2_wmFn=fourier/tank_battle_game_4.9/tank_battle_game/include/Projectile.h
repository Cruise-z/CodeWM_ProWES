#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Projectile represents a game entity that moves and can detect collisions.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at a given position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Move the projectile one step forward
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * 
     * @return std::pair<int, int> Current position as (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if this projectile has collided with a tank
     * 
     * @param tank Tank to check collision against
     * @return true If collision detected
     * @return false If no collision detected
     */
    bool check_collision(const class Tank& tank) const;

private:
    std::pair<int, int> position_;
};

#endif // PROJECTILE_H