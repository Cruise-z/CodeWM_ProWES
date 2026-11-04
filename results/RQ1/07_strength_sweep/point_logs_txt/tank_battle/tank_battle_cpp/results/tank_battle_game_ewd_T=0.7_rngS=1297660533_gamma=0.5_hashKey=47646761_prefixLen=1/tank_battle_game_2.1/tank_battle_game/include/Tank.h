#ifndef TANK_H
#define TANK_H

#include <utility>

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position,
 * movement capabilities, and firing mechanism.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A pair representing (x, y) coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @return A new Projectile instance at the tank's current position
     */
    class Projectile fire() const;

private:
    std::pair<int, int> position_;  ///< The current position of the tank
};

#endif // TANK_H