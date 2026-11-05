#ifndef TANK_H
#define TANK_H

#include <memory>

/**
 * @brief Represents a tank entity in the game
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank object
     */
    Tank();

    /**
     * @brief Moves the tank
     */
    void move();

    /**
     * @brief Fires a projectile from the tank
     * @return A unique pointer to the created projectile
     */
    std::unique_ptr<class Projectile> fire();

private:
    int x_;      ///< X coordinate of the tank
    int y_;      ///< Y coordinate of the tank
    int health_; ///< Health points of the tank
};

#endif // TANK_H