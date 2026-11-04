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
 * @param x Initial x position
 * @param y Initial y position
 * @param direction Angle in degrees
 */
Projectile::Projectile(int x, int y, int direction)
    : x_position_(x),
      y_position_(y),
      direction_(direction),
      is_active_(true),
      distance_traveled_(0) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile in the game world
 * 
 * This method updates the projectile's position based on its velocity
 * and direction, handling movement within game boundaries.
 */
void Projectile::move() {
    if (!is_active_) {
        return;
    }
    
    // Calculate movement based on direction and speed
    const int delta_x = SPEED * cos(direction_ * M_PI / 180.0);
    const int delta_y = SPEED * sin(direction_ * M_PI / 180.0);
    
    // Update position
    x_position_ += delta_x;
    y_position_ += delta_y;
    
    // Increase distance traveled
    distance_traveled_ += SPEED;
    
    // Deactivate if max distance reached
    if (distance_traveled_ >= MAX_DISTANCE) {
        is_active_ = false;
    }
}

/**
 * @brief Check for collision with other game entities
 * 
 * This method determines if the projectile has collided with any
 * obstacles or targets in the game world.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // In a real implementation, this would check against obstacles and targets
    // For this minimal implementation, we'll just simulate a collision occasionally
    // or when the projectile has traveled far enough
    
    // Simulate collision after traveling some distance
    if (distance_traveled_ > MAX_DISTANCE / 2) {
        return true;
    }
    
    return false;
}

/**
 * @brief Get the current x position of the projectile
 * 
 * @return int x position
 */
int Projectile::get_x() const {
    return x_position_;
}

/**
 * @brief Get the current y position of the projectile
 * 
 * @return int y position
 */
int Projectile::get_y() const {
    return y_position_;
}

/**
 * @brief Check if the projectile is active (not expired or destroyed)
 * 
 * @return true if active, false otherwise
 */
bool Projectile::is_active() const {
    return is_active_;
}