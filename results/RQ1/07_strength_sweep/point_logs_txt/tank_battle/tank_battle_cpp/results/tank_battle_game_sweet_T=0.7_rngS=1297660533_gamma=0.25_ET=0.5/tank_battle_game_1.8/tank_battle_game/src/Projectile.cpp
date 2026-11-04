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
 * @brief Construct a new Projectile object at default position (0, 0) with zero velocity
 */
Projectile::Projectile() : x_(0.0f), y_(0.0f), vel_x_(0.0f), vel_y_(0.0f) {}

/**
 * @brief Construct a new Projectile object at specified position with specified velocity
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param vel_x Velocity in x direction
 * @param vel_y Velocity in y direction
 */
Projectile::Projectile(float x, float y, float vel_x, float vel_y) 
    : x_(x), y_(y), vel_x_(vel_x), vel_y_(vel_y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its velocity
 * 
 * Updates the projectile's position according to its current velocity.
 */
void Projectile::move() {
    x_ += vel_x_;
    y_ += vel_y_;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * Determines whether this projectile occupies the same position as another projectile.
 * 
 * @param other The other projectile to check against
 * @return true if the projectiles occupy the same position
 * @return false if the projectiles do not occupy the same position
 */
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_ && y_ == other.y_);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return float The x coordinate
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return float The y coordinate
 */
float Projectile::get_y() const {
    return y_;
}