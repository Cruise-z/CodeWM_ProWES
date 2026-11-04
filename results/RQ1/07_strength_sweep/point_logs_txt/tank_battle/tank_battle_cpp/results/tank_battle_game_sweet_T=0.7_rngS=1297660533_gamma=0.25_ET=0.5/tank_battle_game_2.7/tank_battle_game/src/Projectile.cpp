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
 * @brief Constructs a new Projectile instance at the origin.
 * 
 * Initializes the projectile at position (0, 0) with zero velocity.
 */
Projectile::Projectile() : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f) {}

/**
 * @brief Constructs a new Projectile instance at specified position and velocity.
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param vx Velocity in x-direction
 * @param vy Velocity in y-direction
 */
Projectile::Projectile(float x, float y, float vx, float vy) 
    : x_(x), y_(y), vx_(vx), vy_(vy) {}

/**
 * @brief Moves the projectile based on its current velocity.
 * 
 * Updates the projectile's position according to its velocity.
 */
void Projectile::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * @brief Checks for collision with another projectile.
 * 
 * Determines whether this projectile intersects with another projectile
 * based on their positions.
 * 
 * @param other The other projectile to check collision against
 * @return true if projectiles collide, false otherwise
 */
bool Projectile::check_collision(const Projectile& other) const {
    // Simple collision detection based on position equality
    // In a real game, this might be more sophisticated (e.g., bounding box checks)
    return (x_ == other.x_ && y_ == other.y_);
}

/**
 * @brief Gets the current x-coordinate of the projectile.
 * 
 * @return The x-coordinate of the projectile
 */
float Projectile::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the projectile.
 * 
 * @return The y-coordinate of the projectile
 */
float Projectile::get_y() const {
    return y_;
}