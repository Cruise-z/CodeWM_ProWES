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

#include "Projectile.h"
#include "Tank.h"
#include <cmath>

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y),
      direction_(0) {}  // Default direction is 0 degrees (facing right)

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile by one unit in its current direction
 * 
 * This method updates the projectile's position based on its current direction.
 */
void Projectile::move() {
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
 * @brief Check if the projectile collides with a given tank
 * 
 * This method determines whether the projectile's current position
 * matches the tank's position, indicating a collision.
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if projectile and tank occupy the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int The x-coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int The y-coordinate
 */
int Projectile::get_y() const {
    return y_;
}