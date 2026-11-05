#ifndef PROJECTILE_H
#define PROJECTILE_H

#include <utility>

/**
 * @brief Represents a projectile entity in the game.
 *        Handles projectile movement and collision detection.
 */
class Projectile {
public:
    /**
     * @brief Construct a new Projectile object at specified position
     * @param x X coordinate
     * @param y Y coordinate
     */
    Projectile(int x, int y);

    /**
     * @brief Move the projectile one step forward
     */
    void move();

    /**
     * @brief Get the current position of the projectile
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Check if this projectile collides with a tank
     * @param tank Tank to check collision against
     * @return True if collision occurs, false otherwise
     */
    bool check_collision(const class Tank& tank) const;

private:
    std::pair<int, int> position_;  ///< Current position of the projectile
    static constexpr int MOVE_STEP_ = 1;  ///< Distance moved per step
};

#endif // PROJECTILE_H