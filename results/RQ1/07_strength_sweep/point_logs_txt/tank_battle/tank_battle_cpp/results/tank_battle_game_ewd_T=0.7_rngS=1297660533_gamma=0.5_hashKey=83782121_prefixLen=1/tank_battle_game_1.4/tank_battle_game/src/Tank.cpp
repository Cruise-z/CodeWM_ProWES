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
Tank::Tank() : x_(0.0f), y_(0.0f) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank
 * 
 * This method handles the tank's movement logic.
 */
void Tank::move() {
    // Simple movement logic - move right by 1 unit
    x_ += 1.0f;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * This method creates and launches a projectile from the tank's current position.
 */
void Tank::fire() {
    // In a more complex implementation, this would create a projectile
    // and set its initial position to the tank's current position
    // For now, we'll just log that the tank fired
}

/**
 * @brief Set the tank's position
 * 
 * @param x X coordinate of the tank's position
 * @param y Y coordinate of the tank's position
 */
void Tank::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the tank's position
 * 
 * @param x Reference to store the X coordinate
 * @param y Reference to store the Y coordinate
 */
void Tank::getPosition(float& x, float& y) const {
    x = x_;
    y = y_;
}