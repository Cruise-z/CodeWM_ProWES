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
      speed_(5) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * This method updates the tank's position based on its current direction
 * and speed. Implementation details are left to the specific tank behavior.
 */
void Tank::move() {
    // Simple movement logic: move forward in current direction
    // For simplicity, assume movement is along x-axis
    x_position_ += speed_ * (direction_ == 0 ? 1 : 0);
    y_position_ += speed_ * (direction_ == 90 ? 1 : 0);
}

/**
 * @brief Fire a projectile
 * 
 * This method creates and launches a projectile from the tank's current
 * position and orientation. The projectile will then follow its own
 * trajectory until it collides with something or goes out of bounds.
 */
void Tank::fire() {
    // In a full implementation, this would create a projectile
    // For now, we just ensure the method exists as per the interface
    // Actual projectile creation would happen in the GameEngine
}