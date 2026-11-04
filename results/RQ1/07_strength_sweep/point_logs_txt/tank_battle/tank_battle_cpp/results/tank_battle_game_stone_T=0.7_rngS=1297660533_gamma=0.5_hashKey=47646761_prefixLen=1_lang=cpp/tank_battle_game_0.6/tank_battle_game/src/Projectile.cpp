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
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * Updates the projectile's position based on its current velocity
 * or movement logic.
 */
void Projectile::move() {
    // Simple movement: move 1 unit in x and y direction
    x_ += 1.0f;
    y_ += 1.0f;
}

/**
 * @brief Check if this projectile collides with a given tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision detected
 * @return false if no collision detected
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple collision detection: check if distance between projectile and tank is less than 1.0
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Collision if distance is less than 1.0 (considering projectile and tank as points with radius 1.0)
    return distance_squared < 1.0f;
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return float The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return float The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}