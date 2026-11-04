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
#include "Projectile.h"
#include <memory>

/**
 * @brief Construct a new Tank object
 */
Tank::Tank() {
    // Initialize tank properties with default values
    position_x_ = 0.0;
    position_y_ = 0.0;
    direction_ = 0.0;
    speed_ = 1.0;
}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() {
    // No dynamic memory management needed for simple members
}

/**
 * @brief Move the tank to a new position
 * 
 * This method updates the tank's position based on its current direction and speed.
 */
void Tank::move() {
    // Simple movement logic: move forward in current direction
    position_x_ += speed_ * cos(direction_);
    position_y_ += speed_ * sin(direction_);
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and launches a projectile from the tank's current position.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // The projectile will inherit the tank's direction and speed
    auto* projectile = new Projectile();
    projectile->set_position(position_x_, position_y_);
    projectile->set_direction(direction_);
    projectile->set_speed(speed_);
    
    return projectile;
}