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
Projectile::Projectile(float x, float y)
    : x_(x), y_(y), vx_(1.0f), vy_(1.0f) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile by one step
 * 
 * Updates the projectile's position based on its velocity.
 */
void Projectile::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple distance-based collision detection
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision radius of 1.0f for simplicity
    const float collision_radius_squared = 1.0f * 1.0f;
    
    return distance_squared <= collision_radius_squared;
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return float Current x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return float Current y coordinate
 */
float Projectile::get_y() const {
    return y_;
}