/*
 * Tank.h
 *
 * This header file declares the Tank class, which represents a tank entity
 * in the TankGame. It encapsulates the behavior of tank movement and firing.
 */

#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 *
 * This class encapsulates the properties and behaviors of a tank,
 * including its position and movement capabilities.
 */
class Tank {
public:
    /**
     * @brief Construct a new Tank object at the specified position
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
     * @brief Move the tank to a new position
     * 
     * @param new_x New x-coordinate
     * @param new_y New y-coordinate
     */
    void move(int new_x, int new_y);

    /**
     * @brief Get the current x-coordinate of the tank
     * 
     * @return int Current x-coordinate
     */
    int get_x() const;

    /**
     * @brief Get the current y-coordinate of the tank
     * 
     * @return int Current y-coordinate
     */
    int get_y() const;

    /**
     * @brief Fire a projectile from the tank's position
     * 
     * @param target_x Target x-coordinate for the projectile
     * @param target_y Target y-coordinate for the projectile
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire(int target_x, int target_y);

private:
    int x_;  ///< Current x-coordinate of the tank
    int y_;  ///< Current y-coordinate of the tank
};

#endif // TANK_H