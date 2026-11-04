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
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate.
 * @param y The initial y-coordinate.
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x The new x-coordinate.
 * @param y The new y-coordinate.
 */
void Projectile::move(int x, int y) {
    position_.x = x;
    position_.y = y;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return The current position of the projectile.
 */
Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Checks if the projectile has collided with a target at the specified position.
 * 
 * @param target_x The x-coordinate of the target.
 * @param target_y The y-coordinate of the target.
 * @return True if there is a collision, false otherwise.
 */
bool Projectile::check_collision(int target_x, int target_y) const {
    return (position_.x == target_x && position_.y == target_y);
}