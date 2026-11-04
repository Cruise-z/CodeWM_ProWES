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
#include "Tank.h"

/**
 * @brief Construct a new Projectile object at a given position
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_{x, y} {}

/**
 * @brief Move the projectile one step forward
 */
void Projectile::move() {
    position_.y += 1; // Assuming upward movement
}

/**
 * @brief Get the current position of the projectile
 * @return Position as a struct with x and y coordinates
 */
Projectile::Position Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if this projectile has collided with a tank
 * @param tank The tank to check collision against
 * @return True if collision occurred, false otherwise
 */
bool Projectile::check_collision(const class Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.x == tank_pos.x && position_.y == tank_pos.y);
}