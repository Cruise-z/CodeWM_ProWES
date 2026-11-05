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
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Projectile(int x = 0, int y = 0);

    /**
     * @brief Move the projectile one step forward
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * @return Pair of (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if this projectile collides with a tank
     * @param tank Reference to the tank to check against
     * @return True if collision detected, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    std::pair<int, int> position_;
};

#endif // PROJECTILE_H