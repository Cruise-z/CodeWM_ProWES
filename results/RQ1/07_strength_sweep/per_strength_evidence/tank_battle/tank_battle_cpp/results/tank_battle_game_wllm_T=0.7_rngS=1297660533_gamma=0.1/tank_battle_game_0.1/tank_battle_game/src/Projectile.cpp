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
#include <cmath>

Projectile::Projectile(float x, float y)
    : x_(x),
      y_(y) {}

void Projectile::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

bool Projectile::check_collision(const Tank& tank) const {
    const float tank_x = tank.get_x();
    const float tank_y = tank.get_y();
    
    // Simple distance-based collision detection
    const float dx = x_ - tank_x;
    const float dy = y_ - tank_y;
    const float distance_squared = dx * dx + dy * dy;
    
    // Assume collision if distance is less than a threshold (e.g., 1.0 unit)
    const float collision_threshold_squared = 1.0f * 1.0f;
    return distance_squared <= collision_threshold_squared;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}