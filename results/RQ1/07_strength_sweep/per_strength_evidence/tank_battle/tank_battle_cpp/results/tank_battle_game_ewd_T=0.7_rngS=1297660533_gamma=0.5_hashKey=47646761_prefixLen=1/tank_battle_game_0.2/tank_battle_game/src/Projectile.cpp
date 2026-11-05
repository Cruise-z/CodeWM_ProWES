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
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * Updates the projectile's position based on its current trajectory
 */
void Projectile::move() {
    // Simple movement: move one unit in x direction
    x_++;
}

/**
 * @brief Check collision with a tank
 * 
 * Determines if this projectile has collided with the specified tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Collision occurs when projectile and tank occupy the same position
    return (x_ == tank.get_x() && y_ == tank.get_y());
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return int X-coordinate of the projectile
 */
int Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return int Y-coordinate of the projectile
 */
int Projectile::get_y() const {
    return y_;
}