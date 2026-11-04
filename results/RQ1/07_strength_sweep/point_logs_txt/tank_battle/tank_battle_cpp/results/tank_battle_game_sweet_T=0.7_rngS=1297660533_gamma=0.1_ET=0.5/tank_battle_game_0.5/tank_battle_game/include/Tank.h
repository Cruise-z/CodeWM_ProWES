#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement
 * and firing projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank by specified deltas
     * 
     * @param dx Change in x coordinate
     * @param dy Change in y coordinate
     */
    void move(float dx, float dy);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return std::unique_ptr<Projectile> Pointer to the fired projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Get the current x coordinate of the tank
     * 
     * @return float Current x coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current y coordinate of the tank
     * 
     * @return float Current y coordinate
     */
    float get_y() const;

private:
    float x_;  ///< Current x coordinate
    float y_;  ///< Current y coordinate
};

#endif // TANK_H