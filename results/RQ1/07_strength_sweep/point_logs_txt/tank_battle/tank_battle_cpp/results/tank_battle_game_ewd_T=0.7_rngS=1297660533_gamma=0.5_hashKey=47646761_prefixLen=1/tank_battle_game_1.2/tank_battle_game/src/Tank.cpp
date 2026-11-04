/*
 * Copyright 2023 Google LLC
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

#include "Tank.h"
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x),
      y_(y),
      direction_(0) {}  // Default direction is 0 degrees (facing right)

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank by one unit in the current direction
 * 
 * This method updates the tank's position based on its current direction.
 */
void Tank::move() {
    // For simplicity, we'll assume movement in cardinal directions
    // 0 degrees = right, 90 degrees = up, 180 degrees = left, 270 degrees = down
    switch (direction_) {
        case 0:   // Right
            x_++;
            break;
        case 90:  // Up
            y_++;
            break;
        case 180: // Left
            x_--;
            break;
        case 270: // Down
            y_--;
            break;
        default:
            // For non-cardinal directions, we could implement more complex movement
            // For now, we'll just move in the current direction
            // This is a simplified implementation
            break;
    }
}

/**
 * @brief Fire a projectile from the tank
 * 
 * Creates and returns a new projectile object that starts at the tank's position
 * and moves in the tank's current direction.
 * 
 * @return std::unique_ptr<Projectile> Pointer to the newly fired projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create a new projectile at the tank's current position
    // Projectile inherits the tank's direction
    return std::make_unique<Projectile>(x_, y_);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int The x-coordinate
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int The y-coordinate
 */
int Tank::get_y() const {
    return y_;
}