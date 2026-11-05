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
#include <cmath>

// Default projectile parameters
static constexpr float kDefaultX = 0.0f;
static constexpr float kDefaultY = 0.0f;
static constexpr float kDefaultAngle = 0.0f;
static constexpr float kDefaultSpeed = 1.0f;
static constexpr bool kDefaultActive = true;

/**
 * @brief Constructs a new Projectile instance.
 * 
 * Initializes the projectile at a given position and with a specified
 * direction and speed.
 * 
 * @param x Initial x-coordinate of the projectile
 * @param y Initial y-coordinate of the projectile
 * @param angle Direction of the projectile in degrees
 * @param speed Speed of the projectile
 */
Projectile::Projectile(float x, float y, float angle, float speed)
    : x_(x), y_(y), angle_(angle), speed_(speed), active_(kDefaultActive) {}

/**
 * @brief Moves the projectile forward.
 * 
 * Updates the projectile's position based on its current direction and speed.
 * This method should be called regularly to update the projectile's location
 * during the game loop.
 */
void Projectile::move() {
    if (!active_) return;
    
    // Calculate movement vector based on angle (in degrees)
    const float radians = angle_ * M_PI / 180.0f;
    x_ += cosf(radians) * speed_;
    y_ += sinf(radians) * speed_;
}

/**
 * @brief Checks for collision with other objects.
 * 
 * Determines whether the projectile has collided with any obstacles or targets.
 * This method should be called during each game loop iteration to detect
 * collisions.
 * 
 * @return true if a collision occurred, false otherwise
 */
bool Projectile::check_collision() {
    if (!active_) return false;
    
    // Simple collision detection: assume collision if projectile moves too far
    // In a real implementation, this would check against actual game objects
    static constexpr float kMaxDistance = 100.0f;
    static constexpr float kStartX = 0.0f;
    static constexpr float kStartY = 0.0f;
    
    const float distance = sqrtf(powf(x_ - kStartX, 2) + powf(y_ - kStartY, 2));
    if (distance > kMaxDistance) {
        active_ = false;
        return true;
    }
    
    // For this simplified version, we'll just return false
    // A real implementation might check against tanks, walls, etc.
    return false;
}