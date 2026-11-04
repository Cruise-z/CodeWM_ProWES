#ifndef TANK_H
#define TANK_H

#include <utility>

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including its position
 * and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object.
     * 
     * Initializes the tank at the origin (0, 0).
     */
    Tank();

    /**
     * @brief Move the tank by the specified offset.
     * 
     * @param dx The change in x-coordinate
     * @param dy The change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Get the current position of the tank.
     * 
     * @return std::pair<int, int> The x and y coordinates of the tank
     */
    std::pair<int, int> get_position() const;

private:
    std::pair<int, int> position_;  ///< Current position of the tank
};

#endif // TANK_H