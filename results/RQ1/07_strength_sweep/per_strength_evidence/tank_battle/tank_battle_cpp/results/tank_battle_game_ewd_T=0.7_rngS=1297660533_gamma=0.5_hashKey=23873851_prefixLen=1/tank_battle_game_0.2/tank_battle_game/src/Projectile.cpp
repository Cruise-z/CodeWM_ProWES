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
#include <cmath>

/**
 * @brief Constructs a new Projectile instance at the specified position.
 * 
 * @param x The initial x-coordinate of the projectile
 * @param y The initial y-coordinate of the projectile
 */
Projectile::Projectile(int x, int y) : position_(x, y) {}

/**
 * @brief Moves the projectile to a new position.
 * 
 * @param x The new x-coordinate
 * @param y The new y-coordinate
 */
void Projectile::move(int x, int y) {
    position_.first = x;
    position_.second = y;
}

/**
 * @brief Gets the current position of the projectile.
 * 
 * @return A pair containing the x and y coordinates
 */
std::pair<int, int> Projectile::get_position() const {
    return position_;
}

/**
 * @brief Checks if this projectile collides with a given tank.
 * 
 * @param tank The tank to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    // Simple distance-based collision detection
    // If the distance between projectile and tank is less than 5 units, consider it a collision
    int dx = position_.first - tank_pos.first;
    int dy = position_.second - tank_pos.second;
    int distance_squared = dx * dx + dy * dy;
    return distance_squared < 25; // 5^2
}