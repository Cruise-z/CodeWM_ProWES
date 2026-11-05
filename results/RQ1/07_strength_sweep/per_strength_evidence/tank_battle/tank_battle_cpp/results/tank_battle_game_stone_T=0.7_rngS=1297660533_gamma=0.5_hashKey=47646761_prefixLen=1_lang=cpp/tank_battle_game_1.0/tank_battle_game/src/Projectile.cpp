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
 * @param x New x-coordinate
 * @param y New y-coordinate
 */
void Projectile::move(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Move the projectile by a relative amount
 * 
 * @param dx Change in x-coordinate
 * @param dy Change in y-coordinate
 */
void Projectile::move_by(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple distance-based collision detection
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than 5 units (arbitrary threshold)
    const float collision_threshold = 5.0f;
    const float threshold_squared = collision_threshold * collision_threshold;
    
    return distance_squared <= threshold_squared;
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