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
 * @param dx Horizontal velocity component
 * @param dy Vertical velocity component
 */
Projectile::Projectile(int x, int y, int dx, int dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * This method updates the projectile's position based on its velocity
 */
void Projectile::move() {
    // Update position based on velocity
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if projectile and tank occupy the same position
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