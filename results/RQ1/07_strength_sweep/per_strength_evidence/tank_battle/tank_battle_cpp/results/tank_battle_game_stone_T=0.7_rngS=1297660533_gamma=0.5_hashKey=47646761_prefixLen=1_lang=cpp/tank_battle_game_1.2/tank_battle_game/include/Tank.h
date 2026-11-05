#ifndef TANK_H
#define TANK_H

#include <memory>

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class handles tank movement and firing behavior.
 * It maintains the tank's position and provides methods for
 * moving and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x = 0, int y = 0);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank by one unit in the current direction
     * 
     * This method updates the tank's position based on its current direction.
     */
    void move();

    /**
     * @brief Fire a projectile from the tank
     * 
     * Creates and returns a new projectile object that starts at the tank's position
     * and moves in the tank's current direction.
     * 
     * @return std::unique_ptr<Projectile> Pointer to the newly fired projectile
     */
    std::unique_ptr<class Projectile> fire();

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int The x-coordinate of the tank
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int The y-coordinate of the tank
     */
    int get_y() const;

private:
    int x_;      ///< Current x-coordinate of the tank
    int y_;      ///< Current y-coordinate of the tank
    int direction_; ///< Direction the tank is facing (0-360 degrees)
};

#endif // TANK_H