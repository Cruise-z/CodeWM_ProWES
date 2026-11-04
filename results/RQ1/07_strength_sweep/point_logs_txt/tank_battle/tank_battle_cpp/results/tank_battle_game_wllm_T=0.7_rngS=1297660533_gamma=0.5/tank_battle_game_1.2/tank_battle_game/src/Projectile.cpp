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

Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

bool Projectile::check_collision(float target_x, float target_y, float radius) const {
    // Simple distance-based collision detection
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    float radius_squared = radius * radius;
    
    return distance_squared <= radius_squared;
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}