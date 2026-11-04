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
      direction_(0),  // Default direction facing east (0 degrees)
      speed_(5) {}     // Default speed of the projectile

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
    // Simple movement: move at a constant speed in the current direction
    // For simplicity, we assume 4 directions (0, 90, 180, 270 degrees)
    switch (direction_) {
        case 0:   // East
            x_ += speed_;
            break;
        case 90:  // North
            y_ += speed_;
            break;
        case 180: // West
            x_ -= speed_;
            break;
        case 270: // South
            y_ -= speed_;
            break;
        default:
            // For other angles, we could implement more complex movement
            // But for this basic implementation, we'll just keep the direction
            break;
    }
}

/**
 * @brief Check if the projectile collides with a given tank
 * 
 * This method determines whether the projectile's current position
 * intersects with the specified tank's position.
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if projectile and tank are at the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int The x-coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int The y-coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}