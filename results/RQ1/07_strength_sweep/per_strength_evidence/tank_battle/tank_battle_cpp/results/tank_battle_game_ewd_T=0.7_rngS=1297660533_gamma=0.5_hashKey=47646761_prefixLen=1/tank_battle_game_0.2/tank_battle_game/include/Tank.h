#ifndef TANK_H
#define TANK_H

#include <memory>

// Forward declaration of Projectile class
class Projectile;

/**
 * @brief Represents a tank entity in the game
 * 
 * This class encapsulates the behavior of a tank including movement and firing
 * capabilities. Tanks can move in four directions and fire projectiles.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at specified position
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     */
    Tank(int x, int y);

    /**
     * @brief Destroy the Tank object
     */
    ~Tank();

    /**
     * @brief Move the tank in a specified direction
     * 
     * @param dx Change in x-coordinate
     * @param dy Change in y-coordinate
     */
    void move(int dx, int dy);

    /**
     * @brief Fire a projectile from the tank
     * 
     * @return std::unique_ptr<Projectile> Pointer to the newly fired projectile
     */
    std::unique_ptr<Projectile> fire();

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int X-coordinate of the tank
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int Y-coordinate of the tank
     */
    int get_y() const;

private:
    // Current position of the tank
    int x_;
    int y_;
};

#endif // TANK_H