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
 * @brief Construct a new Projectile object at default position (0, 0) with default velocity (0, 0)
 */
Projectile::Projectile()
    : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f) {}

/**
 * @brief Construct a new Projectile object at specified position with specified velocity
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param vx Velocity in x direction
 * @param vy Velocity in y direction
 */
Projectile::Projectile(float x, float y, float vx, float vy)
    : x_(x), y_(y), vx_(vx), vy_(vy) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity
 */
void Projectile::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * @brief Check if this projectile collides with another projectile
 * 
 * @param other The other projectile to check collision with
 * @return true if projectiles collide
 * @return false if projectiles don't collide
 */
bool Projectile::check_collision(const Projectile& other) const {
    return (x_ == other.x_) && (y_ == other.y_);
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