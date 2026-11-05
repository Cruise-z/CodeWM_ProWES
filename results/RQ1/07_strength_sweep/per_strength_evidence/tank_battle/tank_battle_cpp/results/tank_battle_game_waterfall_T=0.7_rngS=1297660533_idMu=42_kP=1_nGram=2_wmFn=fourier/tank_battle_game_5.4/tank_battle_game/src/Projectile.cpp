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
#include <utility>

/**
 * @brief Construct a new Projectile object at a given position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Projectile::Projectile(int x, int y) : position_(std::make_pair(x, y)) {}

/**
 * @brief Move the projectile one step forward
 */
void Projectile::move() {
    // Move projectile upwards (assuming Y increases upwards in game coordinates)
    position_.second += 1;
}

/**
 * @brief Get the current position of the projectile
 * 
 * @return std::pair<int, int> Current position as (x, y)
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

/**
 * @brief Check if this projectile collides with a tank
 * 
 * @param tank Tank to check collision against
 * @return true if collision occurs
 * @return false if no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    return (position_.first == tank_pos.first && position_.second == tank_pos.second);
}