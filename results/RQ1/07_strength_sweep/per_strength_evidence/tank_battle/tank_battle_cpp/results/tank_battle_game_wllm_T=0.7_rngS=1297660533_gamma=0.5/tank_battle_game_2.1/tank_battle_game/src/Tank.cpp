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
#include <cmath>

// Default tank parameters
static constexpr float kDefaultX = 0.0f;
static constexpr float kDefaultY = 0.0f;
static constexpr float kDefaultAngle = 0.0f;
static constexpr float kMoveSpeed = 1.0f;

/**
 * @brief Constructs a new Tank instance.
 * 
 * Initializes the tank at a default position and orientation.
 */
Tank::Tank() : x_(kDefaultX), y_(kDefaultY), angle_(kDefaultAngle) {}

/**
 * @brief Moves the tank forward.
 * 
 * Updates the tank's position based on its current direction and speed.
 * This method should be called regularly to update the tank's location
 * during the game loop.
 */
void Tank::move() {
    // Calculate movement vector based on angle (in degrees)
    const float radians = angle_ * M_PI / 180.0f;
    x_ += cosf(radians) * kMoveSpeed;
    y_ += sinf(radians) * kMoveSpeed;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and launches a new projectile from the tank's current position
 * and direction. The projectile will travel in the tank's facing direction
 * until it collides with an object or goes out of bounds.
 * 
 * @return A pointer to the newly created projectile.
 */
Projectile* Tank::fire() {
    // Create projectile at tank's current position and facing direction
    return new Projectile(x_, y_, angle_, kMoveSpeed);
}