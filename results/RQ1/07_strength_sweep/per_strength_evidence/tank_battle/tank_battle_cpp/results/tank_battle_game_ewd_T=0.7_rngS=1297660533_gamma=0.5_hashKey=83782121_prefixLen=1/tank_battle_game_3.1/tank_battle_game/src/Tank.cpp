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
 * @brief Constructs a new Tank object
 * 
 * Initializes the tank with default position and state.
 */
Tank::Tank() 
    : x_(0),
      y_(0),
      direction_(0),
      is_firing_(false) {
}

/**
 * @brief Moves the tank in the current direction
 * 
 * Updates the tank's position based on its current direction
 * and speed. This method should be called regularly during
 * the game loop.
 */
void Tank::move() {
    // Simple movement logic - move one unit in the current direction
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
 * @brief Fires a projectile from the tank
 * 
 * Creates and launches a projectile in the direction the tank
 * is currently facing. The projectile will then travel until
 * it either hits something or goes out of bounds.
 * 
 * @return true if projectile was successfully fired, false otherwise
 */
bool Tank::fire() {
    // In a more complex implementation, this would create a projectile
    // and return true if successful. For simplicity, we just set the firing flag.
    is_firing_ = true;
    return true;
}