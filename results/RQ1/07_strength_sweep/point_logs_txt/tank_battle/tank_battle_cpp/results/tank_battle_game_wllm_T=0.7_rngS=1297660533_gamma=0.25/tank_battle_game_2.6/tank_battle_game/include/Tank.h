#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game.
 *        Handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance.
     */
    Tank();

    /**
     * @brief Moves the tank to a new position.
     *        This method updates the tank's internal state to reflect movement.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * @return A unique pointer to the newly fired projectile.
     *         Returns nullptr if firing is not possible.
     */
    std::unique_ptr<Projectile> fire();

private:
    // Tank position and state variables could be added here
    // For now, keeping it minimal as per the design
};

#endif // TANK_H