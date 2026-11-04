#ifndef TANK_H
#define TANK_H

#include <memory>

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class handles tank movement and firing behavior.
 * It maintains the tank's position and can create projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x-coordinate
     * @param y Initial y-coordinate
     */
    Tank(int x, int y);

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
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @return std::unique_ptr<Projectile> Pointer to the fired projectile
     */
    std::unique_ptr<class Projectile> fire();

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int X-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int Y-coordinate
     */
    int get_y() const;

private:
    int x_; ///< Current x-coordinate
    int y_; ///< Current y-coordinate
};

#endif // TANK_H