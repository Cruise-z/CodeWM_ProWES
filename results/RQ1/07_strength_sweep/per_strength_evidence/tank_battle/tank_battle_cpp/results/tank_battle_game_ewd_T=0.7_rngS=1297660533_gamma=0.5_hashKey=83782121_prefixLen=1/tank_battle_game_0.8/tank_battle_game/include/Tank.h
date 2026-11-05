#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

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
     * @brief Moves the tank one unit in the current direction.
     * 
     * This method updates the tank's position based on its current direction.
     */
    void move();

    /**
     * @brief Fires a projectile from the tank.
     * 
     * Creates and returns a new projectile at the tank's current position.
     * 
     * @return A unique pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank
     */
    int get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank
     */
    int get_y() const;

private:
    int x_;     ///< Current x-coordinate of the tank
    int y_;     ///< Current y-coordinate of the tank
    int direction_; ///< Current direction of the tank (0-3 representing North, East, South, West)
};

#endif // TANK_H