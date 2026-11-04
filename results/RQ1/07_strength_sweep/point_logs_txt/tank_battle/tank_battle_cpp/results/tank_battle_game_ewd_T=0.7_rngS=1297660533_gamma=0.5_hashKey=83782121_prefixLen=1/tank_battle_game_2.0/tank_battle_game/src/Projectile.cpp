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
 * @brief Constructs a new Projectile instance
 */
Projectile::Projectile()
    : position_x_(0.0),
      position_y_(0.0),
      velocity_x_(0.0),
      velocity_y_(0.0),
      active_(true) {}

/**
 * @brief Moves the projectile according to its current trajectory
 * 
 * This method updates the projectile's position based on its velocity
 * and direction. The actual implementation depends on game physics
 * and movement rules.
 */
void Projectile::move() {
    if (!active_) {
        return;
    }
    
    // Update position based on velocity
    position_x_ += velocity_x_;
    position_y_ += velocity_y_;
}

/**
 * @brief Checks if the projectile has collided with another object
 * 
 * This method determines whether the projectile has intersected with
 * another game object (such as a tank). Collision detection logic
 * should be implemented based on game rules and object positions.
 * 
 * @return bool True if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // For this basic implementation, we'll consider a collision
    // if the projectile has moved a certain distance or hits a boundary
    // In a more complex game, this would check against other game objects
    
    // Simple collision detection - if projectile goes too far, consider it a hit
    // or if it goes off-screen (example boundaries)
    const double max_distance = 100.0;
    const double boundary = 500.0;
    
    // Check if projectile has traveled too far
    double distance_traveled = sqrt(position_x_ * position_x_ + position_y_ * position_y_);
    if (distance_traveled > max_distance) {
        return true;
    }
    
    // Check if projectile went out of bounds
    if (abs(position_x_) > boundary || abs(position_y_) > boundary) {
        return true;
    }
    
    // For now, assume no collision unless specified otherwise
    // In a real implementation, this would check against other objects
    return false;
}