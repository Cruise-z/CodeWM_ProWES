#ifndef TANK_H
#define TANK_H

#include <utility>

/**
 * @brief Tank represents a game entity that can move and fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at position (0, 0)
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return std::pair<int, int> Current position as (x, y)
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire() const;

private:
    std::pair<int, int> position_;
};

#endif // TANK_H