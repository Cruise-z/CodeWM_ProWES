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
 * @brief Construct a new Projectile object.
 * @param x Initial x-coordinate
 * @param y Initial y-coordinate
 * @param dx X-component of velocity
 * @param dy Y-component of velocity
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Move the projectile according to its velocity.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if the projectile collides with a target.
 * @param target_x X-coordinate of target
 * @param target_y Y-coordinate of target
 * @param target_radius Radius of target
 * @return True if collision occurs, false otherwise
 */
bool Projectile::check_collision(float target_x, float target_y, float target_radius) const {
    // Calculate distance squared between projectile and target
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Calculate sum of radii squared
    float radius_sum = target_radius;
    float radius_sum_squared = radius_sum * radius_sum;
    
    // Collision occurs if distance squared is less than or equal to sum of radii squared
    return distance_squared <= radius_sum_squared;
}

/**
 * @brief Get the current x-coordinate of the projectile.
 * @return Current x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the projectile.
 * @return Current y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}