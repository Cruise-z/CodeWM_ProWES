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
 * @brief Construct a new Projectile object at a given position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile forward
 * 
 * This method updates the projectile's position, typically moving it upward
 * by one unit each time it's called.
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position Current position of the projectile
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a given position
 * 
 * @param x X coordinate to check collision against
 * @param y Y coordinate to check collision against
 * @return true If the projectile's current position matches the given coordinates
 * @return false If the projectile's current position does not match the given coordinates
 */
bool Projectile::check_collision(int x, int y) const {
    return (position_.x == x && position_.y == y);
}