#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration of Projectile class
class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior and state of a tank,
 * including its position, movement capabilities, and ability to fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the tank in the specified direction
     * 
     * @param dx Change in x-coordinate
     * @param dy Change in y-coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return float The x-coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return float The y-coordinate
     */
    float get_y() const;

private:
    float x_;  ///< Current x-coordinate of the tank
    float y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H