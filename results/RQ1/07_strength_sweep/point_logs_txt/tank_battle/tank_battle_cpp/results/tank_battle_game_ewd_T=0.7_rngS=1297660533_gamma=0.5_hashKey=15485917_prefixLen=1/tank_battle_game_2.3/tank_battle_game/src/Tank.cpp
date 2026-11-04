/*
 * Tank.cpp
 *
 * This file implements the Tank class, which represents a tank entity
 * in the TankGame.
 */

#include "Tank.h"
#include <iostream>

/**
 * @brief Construct a new Tank object at the specified position
 *
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank to a new position
 *
 * @param new_x New x-coordinate
 * @param new_y New y-coordinate
 */
void Tank::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Get the current x-coordinate of the tank
 *
 * @return Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 *
 * @return Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank
 *
 * @param target_x Target x-coordinate for the projectile
 * @param target_y Target y-coordinate for the projectile
 * @return True if projectile was fired successfully, false otherwise
 */
bool Tank::fire(int target_x, int target_y) {
    // In a more complex implementation, this would create and launch a projectile
    // For now, we'll just return true to indicate success
    std::cout << "Tank fired a projectile towards (" << target_x << ", " << target_y << ")" << std::endl;
    return true;
}