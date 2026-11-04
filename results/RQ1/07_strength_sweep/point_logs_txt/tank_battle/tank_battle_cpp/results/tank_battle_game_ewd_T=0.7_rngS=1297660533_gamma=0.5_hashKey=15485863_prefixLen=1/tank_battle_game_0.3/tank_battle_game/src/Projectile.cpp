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
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Move the projectile to a new position
 * 
 * @param new_x New x coordinate
 * @param new_y New y coordinate
 */
void Projectile::move(int new_x, int new_y) {
    x_ = new_x;
    y_ = new_y;
}

/**
 * @brief Move the projectile one step forward
 * 
 * This method moves the projectile one unit in its current direction
 */
void Projectile::move() {
    // Simple movement: move one unit right
    x_++;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if projectile and tank are at the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return Current x coordinate
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return Current y coordinate
 */
int Projectile::get_y() const {
    return y_;
}