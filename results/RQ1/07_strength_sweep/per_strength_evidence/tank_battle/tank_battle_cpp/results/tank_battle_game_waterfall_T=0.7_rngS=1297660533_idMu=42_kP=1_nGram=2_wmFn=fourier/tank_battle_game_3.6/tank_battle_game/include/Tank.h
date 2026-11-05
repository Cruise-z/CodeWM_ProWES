#ifndef TANK_H
#define TANK_H

#include <memory>

class Projectile;

/**
 * @brief Tank represents a tank entity in the game.
 *        It handles tank movement and firing behavior.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    explicit Tank(float x = 0.0f, float y = 0.0f);

    /**
     * @brief Move the tank to a new position
     * 
     * @param x New x coordinate
     * @param y New y coordinate
     */
    void move(float x, float y);

    /**
     * @brief Fire a projectile from the tank's current position
     * 
     * @return std::unique_ptr<Projectile> Pointer to the fired projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Get the current position of the tank
     * 
     * @return float X coordinate
     */
    float get_x() const;

    /**
     * @brief Get the current position of the tank
     * 
     * @return float Y coordinate
     */
    float get_y() const;

private:
    float x_;
    float y_;
};

#endif // TANK_H