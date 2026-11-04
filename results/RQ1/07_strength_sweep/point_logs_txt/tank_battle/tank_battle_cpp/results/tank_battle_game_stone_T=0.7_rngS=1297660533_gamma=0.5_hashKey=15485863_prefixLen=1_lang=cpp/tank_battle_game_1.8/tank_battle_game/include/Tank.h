#ifndef TANK_H
#define TANK_H

#include <memory>

/**
 * @brief Simple struct to represent a 2D position
 */
struct Position {
    int x;
    int y;
};

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at origin (0, 0)
     */
    Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x The new x coordinate
     * @param y The new y coordinate
     */
    void move(int x, int y);

    /**
     * @brief Get the current position of the tank
     * 
     * @return Position The current position
     */
    Position get_position() const;

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
     */
    std::unique_ptr<class Projectile> fire();

private:
    Position position_;  ///< Current position of the tank
};

#endif // TANK_H