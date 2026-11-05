#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including
 * movement and firing capabilities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object
     * 
     * Initializes the tank with default position and state.
     */
    Tank();

    /**
     * @brief Moves the tank forward
     * 
     * Updates the tank's position based on its current direction
     * and speed.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * 
     * Creates and returns a new projectile object that will be
     * launched from the tank's current position and direction.
     * 
     * @return std::unique_ptr<Projectile> Pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

private:
    int x_;     ///< X coordinate of the tank's position
    int y_;     ///< Y coordinate of the tank's position
    int speed_; ///< Movement speed of the tank
};

#endif // TANK_H