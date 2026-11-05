#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration of Projectile class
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
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Moves the tank to a new position.
     * 
     * @param new_x The new x-coordinate
     * @param new_y The new y-coordinate
     */
    void move(float new_x, float new_y);

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A unique pointer to the newly fired projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    float get_y() const;

private:
    float x_; ///< The current x-coordinate of the tank
    float y_; ///< The current y-coordinate of the tank
};

#endif // TANK_H