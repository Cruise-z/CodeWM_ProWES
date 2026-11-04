#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game.
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
 * and firing projectiles. It maintains its position and provides methods
 * to interact with other game entities.
 */
class Tank {
public:
    /**
     * @brief Constructs a new Tank instance at the specified position.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate of the tank
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate of the tank
     */
    float get_y() const;

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fires a projectile from the tank's current position.
     * 
     * @param target_x The target x-coordinate for the projectile
     * @param target_y The target y-coordinate for the projectile
     * @return A unique pointer to the fired projectile
     */
    std::unique_ptr<Projectile> fire(float target_x, float target_y);

private:
    float x_;  ///< Current x-coordinate of the tank
    float y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H