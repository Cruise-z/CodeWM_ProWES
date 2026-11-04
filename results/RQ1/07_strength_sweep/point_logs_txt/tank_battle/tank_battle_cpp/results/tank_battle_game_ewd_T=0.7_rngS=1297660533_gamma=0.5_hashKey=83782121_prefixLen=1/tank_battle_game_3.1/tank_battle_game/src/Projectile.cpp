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
 * @brief Constructs a new Projectile object
 * 
 * Initializes the projectile with default position and state.
 */
Projectile::Projectile() 
    : x_(0),
      y_(0),
      direction_(0),
      active_(false) {
}

/**
 * @brief Moves the projectile forward
 * 
 * Updates the projectile's position based on its current direction
 * and speed. This method should be called regularly during
 * the game loop.
 */
void Projectile::move() {
    // Simple movement logic - move one unit in the current direction
    if (!active_) {
        return;
    }
    
    switch (direction_) {
        case 0: // North
            y_++;
            break;
        case 1: // East
            x_++;
            break;
        case 2: // South
            y_--;
            break;
        case 3: // West
            x_--;
            break;
    }
}

/**
 * @brief Checks for collision with other game objects
 * 
 * Determines whether the projectile has collided with any obstacles
 * or targets. This method should be called during each frame to
 * detect interactions.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    // For this minimal implementation, we'll simulate a simple collision
    // detection with a fixed target position (1, 1)
    // In a full implementation, this would check against actual game objects
    if (!active_) {
        return false;
    }
    
    // Simulate collision with target at position (1, 1)
    if (x_ == 1 && y_ == 1) {
        return true;
    }
    
    // For demo purposes, also consider collision if projectile goes out of bounds
    if (x_ < -10 || x_ > 10 || y_ < -10 || y_ > 10) {
        return true;
    }
    
    return false;
}