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

/**
 * @brief Construct a new Projectile object at a specified position.
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Move the projectile according to its trajectory.
 */
void Projectile::move() {
    // Move projectile upward (positive y direction)
    y_ += SPEED_;
}

/**
 * @brief Get the current x coordinate of the projectile.
 * 
 * @return float Current x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile.
 * 
 * @return float Current y coordinate
 */
float Projectile::get_y() const {
    return y_;
}

/**
 * @brief Check if the projectile collides with a target.
 * 
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @param target_radius Radius of the target
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(float target_x, float target_y, float target_radius) const {
    // Calculate distance between projectile and target
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with squared radius to avoid sqrt calculation
    float radius_squared = target_radius * target_radius;
    
    return distance_squared <= radius_squared;
}