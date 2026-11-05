#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior of a tank including:
 * - Position tracking
 * - Movement capabilities
 * - Projectile firing
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x The new x-coordinate
     * @param y The new y-coordinate
     */
    void move(int x, int y);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @param target_x The target x-coordinate for the projectile
     * @param target_y The target y-coordinate for the projectile
     * @return std::unique_ptr<Projectile> A pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire(int target_x, int target_y);

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int The x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int The y-coordinate
     */
    int get_y() const;

private:
    int x_;  ///< Current x-coordinate of the tank
    int y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H