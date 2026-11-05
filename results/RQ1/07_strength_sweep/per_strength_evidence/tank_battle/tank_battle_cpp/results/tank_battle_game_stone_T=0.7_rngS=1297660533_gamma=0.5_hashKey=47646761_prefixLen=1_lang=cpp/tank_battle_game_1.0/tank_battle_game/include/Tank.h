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
    Tank(float x, float y);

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
    std::unique_ptr<class Projectile> fire();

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
    float x_; ///< Current x-coordinate of the tank
    float y_; ///< Current y-coordinate of the tank
};

#endif // TANK_H