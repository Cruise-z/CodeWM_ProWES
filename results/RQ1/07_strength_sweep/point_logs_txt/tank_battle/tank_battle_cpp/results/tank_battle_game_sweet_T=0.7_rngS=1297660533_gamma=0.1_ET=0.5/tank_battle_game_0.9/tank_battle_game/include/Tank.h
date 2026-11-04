#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank, including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x-coordinate
     * @param y New y-coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return std::unique_ptr<Projectile> Pointer to the fired projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Get the current position of the tank
     * 
     * @return float X-coordinate of the tank
     */
    float get_x() const;

    /**
     * @brief Get the current position of the tank
     * 
     * @return float Y-coordinate of the tank
     */
    float get_y() const;

private:
    float x_;  ///< Current x-coordinate of the tank
    float y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H