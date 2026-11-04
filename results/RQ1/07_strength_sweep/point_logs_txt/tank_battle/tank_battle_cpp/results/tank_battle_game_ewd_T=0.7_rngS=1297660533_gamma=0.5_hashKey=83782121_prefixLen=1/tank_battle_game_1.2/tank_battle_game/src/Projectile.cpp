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
 * @param x The initial x coordinate
 * @param y The initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile forward
 * 
 * This method updates the projectile's position based on its movement logic.
 */
void Projectile::move() {
    position_.y += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return Position The current position of the projectile
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if the projectile has collided with a target
 * 
 * @param target_x The x coordinate of the target
 * @param target_y The y coordinate of the target
 * @return true if collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision(int target_x, int target_y) {
    return (position_.x == target_x && position_.y == target_y);
}