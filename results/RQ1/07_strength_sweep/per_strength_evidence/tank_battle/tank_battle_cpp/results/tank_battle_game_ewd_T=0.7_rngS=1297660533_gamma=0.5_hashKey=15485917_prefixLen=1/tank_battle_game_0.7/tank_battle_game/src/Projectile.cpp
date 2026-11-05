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
 * @param direction Direction of travel in degrees
 */
Projectile::Projectile(int x, int y, int direction)
    : x_position_(x),
      y_position_(y),
      direction_(direction),
      speed_(10),
      is_active_(true) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method updates the projectile's position based on its direction
 * and speed. The implementation may include boundary checks.
 */
void Projectile::move() {
    // Update position based on direction and speed
    // For simplicity, we assume 0 degrees is right, 90 degrees is up
    x_position_ += speed_ * (direction_ == 0 ? 1 : 0);   // Move right
    x_position_ -= speed_ * (direction_ == 180 ? 1 : 0); // Move left
    y_position_ += speed_ * (direction_ == 90 ? 1 : 0);  // Move up
    y_position_ -= speed_ * (direction_ == 270 ? 1 : 0); // Move down
    
    // In a real implementation, we might want to check boundaries here
    // and deactivate the projectile if it goes off-screen
}

/**
 * @brief Check for collisions with other entities
 * 
 * This method determines if the projectile has collided with any
 * other game entities such as tanks or obstacles.
 * 
 * @return true if collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // In a real implementation, this would check against other entities
    // For this exercise, we'll simulate a collision after some time
    // or if the projectile moves too far
    static int move_count = 0;
    move_count++;
    
    // Simulate collision after 5 moves for testing purposes
    if (move_count > 5) {
        is_active_ = false;
        return true;
    }
    
    return false;
}

/**
 * @brief Get the current x position
 * 
 * @return int Current x coordinate
 */
int Projectile::get_x() const {
    return x_position_;
}

/**
 * @brief Get the current y position
 * 
 * @return int Current y coordinate
 */
int Projectile::get_y() const {
    return y_position_;
}

/**
 * @brief Check if the projectile is active
 * 
 * @return true if the projectile is still in flight, false if it has
 *         expired or hit something
 */
bool Projectile::is_active() const {
    return is_active_;
}