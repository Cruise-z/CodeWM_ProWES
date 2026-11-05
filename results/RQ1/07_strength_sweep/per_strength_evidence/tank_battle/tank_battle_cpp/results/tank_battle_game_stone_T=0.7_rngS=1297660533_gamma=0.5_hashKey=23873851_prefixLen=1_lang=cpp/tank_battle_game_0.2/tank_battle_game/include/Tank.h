#ifndef TANK_H
#define TANK_H

#include <utility>

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the specified position.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Sets the position of the tank.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void set_position(int x, int y);

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A pair containing the x and y coordinates
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A pointer to the newly created projectile
     */
    class Projectile* fire();

private:
    std::pair<int, int> position_;  ///< Current position of the tank
};

#endif // TANK_H