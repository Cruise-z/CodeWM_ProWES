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
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Change in x coordinate per move
 * @param dy Change in y coordinate per move
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : position_({x, y}), velocity_({dx, dy}) {}

/**
 * @brief Move the projectile according to its velocity
 */
void Projectile::move() {
    position_.x += velocity_.x;
    position_.y += velocity_.y;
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
 * @brief Check if the projectile collides with a tank
 * 
 * @param tank Tank to check collision against
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::check_collision(const Tank& tank) const {
    auto tank_pos = tank.get_position();
    const float collision_distance = 1.0f; // Simple collision detection threshold
    
    float dx = position_.x - tank_pos.x;
    float dy = position_.y - tank_pos.y;
    float distance_squared = dx * dx + dy * dy;
    
    return distance_squared <= collision_distance * collision_distance;
}