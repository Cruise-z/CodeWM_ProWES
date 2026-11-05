#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration of Projectile class
class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * The Tank class encapsulates the behavior and properties of a tank,
 * including its position, movement capabilities, and ability to fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x The initial X coordinate of the tank
     * @param y The initial Y coordinate of the tank
     */
    Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank to a new position
     * 
     * @param x The new X coordinate
     * @param y The new Y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @param target_x The target X coordinate for the projectile
     * @param target_y The target Y coordinate for the projectile
     * @return std::unique_ptr<Projectile> A unique pointer to the newly created projectile
     */
    std::unique_ptr<Projectile> fire(float target_x, float target_y);

    /**
     * @brief Get the current X coordinate of the tank
     * 
     * @return float The X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current Y coordinate of the tank
     * 
     * @return float The Y coordinate
     */
    float get_y() const;

private:
    float x_;  ///< Current X coordinate of the tank
    float y_;  ///< Current Y coordinate of the tank
};

#endif // TANK_H