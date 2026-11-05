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
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx X velocity component
 * @param dy Y velocity component
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : position_({x, y}), velocity_({dx, dy}) {}

/**
 * @brief Move the projectile based on its velocity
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
 * @brief Check if the projectile has collided with a given position
 * 
 * @param pos Position to check collision against
 * @return true If collision occurred
 * @return false If no collision occurred
 */
bool Projectile::check_collision(const Position& pos) const {
    // Simple point collision check - projectile collides if it's at the same position
    return (position_.x == pos.x && position_.y == pos.y);
}