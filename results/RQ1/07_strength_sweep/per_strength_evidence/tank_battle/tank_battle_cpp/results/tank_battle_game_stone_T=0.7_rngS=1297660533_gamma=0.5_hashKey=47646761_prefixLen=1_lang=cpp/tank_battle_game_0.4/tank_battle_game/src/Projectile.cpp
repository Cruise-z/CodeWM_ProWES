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
    : x_(x), y_(y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position
 * 
 * This method updates the projectile's position based on its velocity
 * and time elapsed since last update.
 */
void Projectile::move() {
    // Simple movement: move in the current direction at constant velocity
    // For simplicity, we assume movement along x-axis
    x_ += kVelocity_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Reference to the tank to check collision against
 * @return true if collision detected
 * @return false if no collision detected
 */
bool Projectile::check_collision(const Tank& tank) const {
    // Simple collision detection: check if distance between projectile and tank is less than threshold
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Calculate squared distance to avoid sqrt computation
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than 1.0 unit (adjustable threshold)
    const float collision_threshold_squared = 1.0f * 1.0f;
    
    return distance_squared <= collision_threshold_squared;
}

/**
 * @brief Get the current x-coordinate of the projectile
 * 
 * @return float Current x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile
 * 
 * @return float Current y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}