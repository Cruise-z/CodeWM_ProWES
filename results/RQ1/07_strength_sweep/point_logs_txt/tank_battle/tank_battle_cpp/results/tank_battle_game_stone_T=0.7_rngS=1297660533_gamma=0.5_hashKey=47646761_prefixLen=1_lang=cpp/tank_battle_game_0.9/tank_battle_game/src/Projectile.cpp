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
      y_(y),
      velocity_x_(1.0f),  // Move in positive x direction by default
      velocity_y_(0.0f) {
}

float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}

void Projectile::move() {
    x_ += velocity_x_;
    y_ += velocity_y_;
}

bool Projectile::check_collision(const Tank& tank) const {
    // Calculate distance between projectile and tank
    float dx = x_ - tank.get_x();
    float dy = y_ - tank.get_y();
    float distance_squared = dx * dx + dy * dy;
    
    // Compare with squared collision radius to avoid sqrt calculation
    return distance_squared <= (kCollisionRadius * kCollisionRadius);
}