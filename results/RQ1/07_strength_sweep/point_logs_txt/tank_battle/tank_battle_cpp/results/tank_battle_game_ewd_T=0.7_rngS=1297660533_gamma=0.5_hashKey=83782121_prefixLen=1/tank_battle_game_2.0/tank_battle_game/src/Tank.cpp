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
#include <iostream>

/**
 * @brief Constructs a new Tank instance
 */
Tank::Tank() {
    // Initialize tank properties with default values
    position_x_ = 0.0;
    position_y_ = 0.0;
    direction_ = 0.0;
    speed_ = 1.0;
}

/**
 * @brief Moves the tank in the current direction
 * 
 * This method updates the tank's position based on its current direction
 * and speed. The actual implementation depends on game physics and
 * movement rules.
 */
void Tank::move() {
    // Update position based on direction and speed
    position_x_ += speed_ * cos(direction_);
    position_y_ += speed_ * sin(direction_);
    
    // For debugging purposes, output the new position
    std::cout << "Tank moved to position (" << position_x_ << ", " << position_y_ << ")" << std::endl;
}

/**
 * @brief Fires a projectile from the tank
 * 
 * This method creates and launches a projectile from the tank's current
 * position and orientation. The projectile will travel according to game
 * physics rules.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    Projectile* projectile = new Projectile();
    
    // For simplicity in this basic implementation, we'll just return the projectile
    // In a full implementation, this might involve setting the projectile's initial position
    // and direction based on the tank's current state
    
    std::cout << "Tank fired a projectile!" << std::endl;
    return projectile;
}