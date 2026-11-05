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
 * @brief Construct a new Projectile object at specified position
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Projectile::Projectile(float x, float y)
    : position_(x, y), velocity_y_(1.0f) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile forward
 * 
 * This method updates the projectile's position based on its current velocity.
 */
void Projectile::move() {
    position_.y += velocity_y_;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Point2D Current position of the projectile
 */
Point2D Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a target
 * 
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(float target_x, float target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}