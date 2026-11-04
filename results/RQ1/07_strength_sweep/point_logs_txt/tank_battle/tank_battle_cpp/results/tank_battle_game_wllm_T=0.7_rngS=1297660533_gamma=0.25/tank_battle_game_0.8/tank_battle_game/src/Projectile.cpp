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
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(float x, float y) 
    : x_(x), y_(y), 
      velocity_x_(1.0f), velocity_y_(0.0f) {}

/**
 * @brief Moves the projectile by a fixed amount.
 * 
 * Updates the projectile's position based on its current velocity.
 */
void Projectile::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

/**
 * @brief Checks if the projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple collision detection: check if distance between 
    // projectile and tank is less than a threshold (e.g., 1.0 unit)
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Using squared distance to avoid expensive sqrt operation
    return distance_squared < 1.0f * 1.0f;
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate
 */
float Projectile::get_y() const {
    return y_;
}