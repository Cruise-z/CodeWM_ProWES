/*
 * Tank.h
 *
 * This header file defines the interface for the Tank class.
 * The Tank class represents a tank entity in the game with movement and firing capabilities.
 */

#ifndef TANK_H
#define TANK_H

/**
 * @brief Represents a tank entity in the game
 *
 * This class encapsulates the behavior of a tank including its position,
 * movement capabilities, and firing functionality.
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
     * @param new_x New x-coordinate for the tank
     * @param new_y New y-coordinate for the tank
     */
    void move(int new_x, int new_y);

    /**
     * @brief Fire a projectile from the tank's current position
     *
     * @param target_x X-coordinate of the target
     * @param target_y Y-coordinate of the target
     * @return Projectile* Pointer to the newly created projectile
     */
    class Projectile* fire(int target_x, int target_y);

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

private:
    // Tank's current position
    int x_;
    int y_;
};

#endif // TANK_H