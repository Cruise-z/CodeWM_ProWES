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

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : x_position_(0),
      y_position_(0),
      velocity_x_(10),
      velocity_y_(0),
      active_(true) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method updates the projectile's position based on its current velocity
 * and direction. Implementation details are left to the specific projectile behavior.
 */
void Projectile::move() {
    if (!active_) {
        return;
    }
    
    x_position_ += velocity_x_;
    y_position_ += velocity_y_;
}

/**
 * @brief Check for collisions
 * 
 * This method determines whether the projectile has collided with any game objects
 * such as tanks or boundaries. Returns true if a collision occurred, false otherwise.
 * 
 * @return true if collision detected
 * @return false if no collision
 */
bool Projectile::check_collision() {
    if (!active_) {
        return false;
    }
    
    // For simplicity in this basic implementation, we'll assume collision
    // occurs if the projectile moves beyond a certain boundary
    // In a full implementation, this would check against other game objects
    
    const int boundary = 1000;  // Example boundary size
    if (x_position_ < 0 || x_position_ > boundary || 
        y_position_ < 0 || y_position_ > boundary) {
        active_ = false;
        return true;
    }
    
    return false;
}

/**
 * @brief Get the projectile's X position
 * 
 * @return int current X position
 */
int Projectile::get_x() const {
    return x_position_;
}

/**
 * @brief Get the projectile's Y position
 * 
 * @return int current Y position
 */
int Projectile::get_y() const {
    return y_position_;
}