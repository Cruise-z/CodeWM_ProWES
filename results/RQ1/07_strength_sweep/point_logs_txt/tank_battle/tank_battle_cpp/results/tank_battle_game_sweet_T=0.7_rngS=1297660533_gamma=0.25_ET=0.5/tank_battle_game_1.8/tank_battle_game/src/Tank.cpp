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

/**
 * @brief Construct a new Tank object at default position (0, 0)
 */
Tank::Tank() : x_(0.0f), y_(0.0f), speed_(1.0f) {}

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(float x, float y) : x_(x), y_(y), speed_(1.0f) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank forward
 * 
 * Updates the tank's position based on its current direction and speed.
 */
void Tank::move() {
    // For simplicity, we'll move the tank forward in the positive x direction
    x_ += speed_;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * Creates and returns a new projectile at the tank's current position
 * with the tank's current direction and speed.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a new projectile at the tank's current position
    // with velocity in the same direction as the tank's movement
    return new Projectile(x_, y_, speed_, 0.0f);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return float The x coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return float The y coordinate
 */
float Tank::get_y() const {
    return y_;
}