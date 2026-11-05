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
#include <cstdlib>
#include <ctime>

/**
 * @brief Construct a new Tank object at the specified position
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(int x, int y)
    : x_(x), y_(y), direction_(0) {
    // Initialize random seed for consistent behavior
    std::srand(static_cast<unsigned int>(std::time(nullptr)));
}

/**
 * @brief Move the tank one unit in the current direction
 * 
 * This method updates the tank's position based on its current direction.
 */
void Tank::move() {
    // Simple movement logic - move in current direction
    // For simplicity, we'll assume direction 0 is right, 90 is up, etc.
    switch (direction_) {
        case 0:  // Right
            x_ += 1;
            break;
        case 90: // Up
            y_ += 1;
            break;
        case 180: // Left
            x_ -= 1;
            break;
        case 270: // Down
            y_ -= 1;
            break;
        default:
            // Random direction for demonstration purposes
            direction_ = std::rand() % 4 * 90;
            move(); // Recursive call to move in new direction
            return;
    }
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and returns a new projectile object
 * that starts from the tank's current position.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    return new Projectile(x_, y_);
}

/**
 * @brief Get the current x-coordinate of the tank
 * 
 * @return int The x-coordinate of the tank
 */
int Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the tank
 * 
 * @return int The y-coordinate of the tank
 */
int Tank::get_y() const {
    return y_;
}