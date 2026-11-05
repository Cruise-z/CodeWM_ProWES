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
#include <cmath>

// Constructor implementation
Projectile::Projectile() 
    : x_(0.0f),
      y_(0.0f),
      velocity_x_(0.0f),
      velocity_y_(0.0f),
      radius_(5.0f),
      lifetime_(100) {}

// Constructor with parameters
Projectile::Projectile(float x, float y, float angle) 
    : x_(x),
      y_(y),
      velocity_x_(10.0f * cos(angle)),
      velocity_y_(10.0f * sin(angle)),
      radius_(5.0f),
      lifetime_(100) {}

// Move method implementation
void Projectile::move() {
    // Update position based on velocity
    x_ += velocity_x_;
    y_ += velocity_y_;
    
    // Decrease lifetime
    if (lifetime_ > 0) {
        lifetime_--;
    }
}

// Check collision method implementation
bool Projectile::check_collision(float target_x, float target_y, float target_radius) {
    // Calculate distance between projectile and target
    float dx = x_ - target_x;
    float dy = y_ - target_y;
    float distance_squared = dx * dx + dy * dy;
    
    // Calculate sum of radii
    float radii_sum = radius_ + target_radius;
    
    // Check if distance is less than or equal to sum of radii
    return distance_squared <= (radii_sum * radii_sum);
}

// Getters for projectile properties
float Projectile::get_x() const {
    return x_;
}

float Projectile::get_y() const {
    return y_;
}

float Projectile::get_radius() const {
    return radius_;
}

int Projectile::get_lifetime() const {
    return lifetime_;
}