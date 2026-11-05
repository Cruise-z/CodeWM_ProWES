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

/**
 * @brief Construct a new Projectile object at the specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x), y_(y), direction_(0) {}

/**
 * @brief Move the projectile one unit forward
 * 
 * This method updates the projectile's position based on its current direction.
 */
void Projectile::move() {
    // Simple movement logic - move in current direction
    switch (direction_) {
        case 0:  // Right
            x_ += SPEED;
            break;
        case 90: // Up
            y_ += SPEED;
            break;
        case 180: // Left
            x_ -= SPEED;
            break;
        case 270: // Down
            y_ -= SPEED;
            break;
        default:
            // Default behavior if direction is invalid
            break;
    }
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * This method determines if the projectile's current position is close enough
 * to the tank's position to constitute a collision.
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: if projectile and tank are at the same position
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