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

#include "Tank.h"

/**
 * @brief Construct a new Tank object
 */
Tank::Tank()
    : x_position_(0),
      y_position_(0),
      direction_(0),
      speed_(5),
      is_alive_(true) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * This method handles the tank's movement logic. The implementation
 * may include updating position based on direction and speed.
 */
void Tank::move() {
    // Simple movement logic - in a real implementation this would be more complex
    // For now, we'll just update the position based on direction and speed
    // This is a placeholder implementation
    x_position_ += speed_ * (direction_ == 0 ? 1 : 0);  // Move right if facing east
    y_position_ += speed_ * (direction_ == 90 ? 1 : 0); // Move up if facing north
}

/**
 * @brief Fire a projectile
 * 
 * This method initiates the firing action of the tank, creating a
 * projectile that will travel in the tank's current direction.
 * 
 * @return true if firing was successful, false otherwise
 */
bool Tank::fire() {
    // In a real implementation, this would create a projectile
    // For this exercise, we'll just return true to indicate success
    return is_alive_;
}