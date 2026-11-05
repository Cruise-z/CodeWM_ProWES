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
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fires a projectile from the tank.
     * 
     * @return A unique pointer to the newly fired projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Gets the current position of the tank.
     * 
     * @return A pair containing the x and y coordinates
     */
    std::pair<float, float> get_position() const;

private:
    float x_; ///< X-coordinate of the tank's position
    float y_; ///< Y-coordinate of the tank's position
};

#endif // TANK_H