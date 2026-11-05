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

/**
 * @brief Construct a new Tank object at position (0, 0)
 */
Tank::Tank() : x_(0.0f), y_(0.0f), dx_(1.0f), dy_(0.0f), speed_(5.0f) {}

/**
 * @brief Construct a new Tank object at specified position
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 */
Tank::Tank(float x, float y) : x_(x), y_(y), dx_(1.0f), dy_(0.0f), speed_(5.0f) {}

/**
 * @brief Destroy the Tank object
 */
Tank::~Tank() = default;

/**
 * @brief Move the tank in its current direction
 * 
 * This method updates the tank's position based on its movement speed
 * and current direction.
 */
void Tank::move() {
    x_ += dx_ * speed_;
    y_ += dy_ * speed_;
}

/**
 * @brief Fire a projectile from the tank
 * 
 * Creates and returns a new projectile instance that moves in the
 * direction the tank is currently facing.
 * 
 * @return Projectile* Pointer to the newly created projectile
 */
Projectile* Tank::fire() {
    // Create a projectile at the tank's position, moving in the tank's direction
    return new Projectile(x_, y_, dx_, dy_);
}

/**
 * @brief Get the current x coordinate of the tank
 * 
 * @return float Current x coordinate
 */
float Tank::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the tank
 * 
 * @return float Current y coordinate
 */
float Tank::getY() const {
    return y_;
}