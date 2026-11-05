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
#include <utility>

/**
 * @brief Construct a new Projectile object.
 * 
 * @param x The initial x-coordinate
 * @param y The initial y-coordinate
 * @param dx The velocity in x-direction
 * @param dy The velocity in y-direction
 */
Projectile::Projectile(int x, int y, int dx, int dy) 
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object.
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile according to its velocity.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if the projectile has collided with a target.
 * 
 * @param target_x The x-coordinate of the target
 * @param target_y The y-coordinate of the target
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (x_ == target_x && y_ == target_y);
}

/**
 * @brief Get the current position of the projectile.
 * 
 * @return A pair representing (x, y) coordinates
 */
std::pair<int, int> Projectile::get_position() const {
    return std::make_pair(x_, y_);
}