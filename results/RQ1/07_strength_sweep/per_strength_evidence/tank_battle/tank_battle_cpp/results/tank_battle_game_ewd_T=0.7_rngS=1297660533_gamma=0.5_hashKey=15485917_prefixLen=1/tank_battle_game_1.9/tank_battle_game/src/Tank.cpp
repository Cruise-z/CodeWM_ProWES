/*
 * Tank.cpp
 *
 * This source file implements the Tank class, which represents a tank entity
 * in the TankGame. It encapsulates the behavior of tank movement and firing.
 */

#include "Tank.h"
#include "Projectile.h"
#include <cmath>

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
 * @return int Current x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int Current y-coordinate
 */
int Tank::get_y() const {
    return y_;
}

/**
 * @brief Fire a projectile from the tank's position
 * 
 * @param target_x Target x-coordinate for the projectile
 * @param target_y Target y-coordinate for the projectile
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire(int target_x, int target_y) {
    // Create and return a new projectile at the tank's position
    // heading towards the target
    return new Projectile(x_, y_, target_x, target_y);
}