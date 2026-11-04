#ifndef TANK_H
#define TANK_H

#include <memory>

/**
 * @brief Represents a tank entity in the game.
 *        Handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * @param x X coordinate
     * @param y Y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * @return Position as a pair of integers (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * @return Shared pointer to the newly created projectile
     */
    std::shared_ptr<class Projectile> fire();

private:
    std::pair<int, int> position_;  ///< Current position of the tank
};

#endif // TANK_H