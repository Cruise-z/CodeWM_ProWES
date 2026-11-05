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
 * @param x Initial X coordinate
 * @param y Initial Y coordinate
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile one step forward
 * 
 * This method updates the projectile's position based on its movement pattern.
 * For this implementation, the projectile moves upward (increasing y-coordinate).
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * @return Current position as a Point struct
 */
Point Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a given point
 * @param x X coordinate to check against
 * @param y Y coordinate to check against
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(int x, int y) const {
    return (position_.x == x && position_.y == y);
}