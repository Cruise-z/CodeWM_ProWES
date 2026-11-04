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
 * @brief Construct a new Projectile object at origin (0, 0).
 */
Projectile::Projectile() : position_(0, 0) {}

/**
 * @brief Construct a new Projectile object at specified position.
 * 
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile to a new position.
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Projectile::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return Position Current position of the projectile
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a target at given coordinates.
 * 
 * @param target_x X coordinate of the target
 * @param target_y Y coordinate of the target
 * @return true If the projectile has collided with the target
 * @return false If the projectile has not collided with the target
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}