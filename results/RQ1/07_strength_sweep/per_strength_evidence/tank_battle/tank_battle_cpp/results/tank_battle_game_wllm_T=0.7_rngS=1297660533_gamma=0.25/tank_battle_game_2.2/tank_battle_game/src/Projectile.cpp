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
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile with default properties such as position,
 * velocity, and damage.
 */
Projectile::Projectile()
    : x_position_(0),
      y_position_(0),
      x_velocity_(10),
      y_velocity_(0),
      damage_(25),
      active_(true) {}

/**
 * @brief Moves the projectile based on its current velocity.
 * 
 * This method updates the projectile's position based on its current
 * velocity. It performs boundary checks to ensure the projectile
 * stays within the game area.
 */
void Projectile::move() {
    // Update position based on velocity
    x_position_ += x_velocity_;
    y_position_ += y_velocity_;
    
    // Simple boundary check - deactivate if off-screen
    // In a real implementation, this would check against actual game boundaries
    if (x_position_ > 1000 || x_position_ < 0) {
        active_ = false;
    }
}

/**
 * @brief Checks for collisions with other game entities.
 * 
 * This method determines whether the projectile has collided with
 * any obstacles or targets. It updates the projectile's state
 * accordingly (e.g., marking it for removal if it hits something).
 * 
 * @return True if a collision occurred, false otherwise.
 */
bool Projectile::check_collision() {
    // Simple collision logic - in a real implementation this would
    // check against actual game entities and return appropriate results
    // For now, we'll simulate a collision every 5 moves
    static int move_count = 0;
    move_count++;
    
    if (move_count >= 5) {
        move_count = 0;
        active_ = false;
        return true;
    }
    
    return false;
}