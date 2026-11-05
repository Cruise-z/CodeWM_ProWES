#ifndef TANK_H
#define TANK_H

#include <utility>

/**
 * Represents a tank entity in the game
 * Encapsulates tank movement and firing behavior
 */
class Tank {
private:
    std::pair<int, int> position_;  ///< Current position of the tank (x, y)

public:
    /**
     * Default constructor
     * Initializes tank at position (0, 0)
     */
    Tank();

    /**
     * Move the tank to a new position
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(int x, int y);

    /**
     * Get current tank position
     * @return Pair containing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * Fire a projectile from the tank's current position
     * @return Projectile object fired from this tank
     */
    class Projectile fire() const;
};

#endif // TANK_H