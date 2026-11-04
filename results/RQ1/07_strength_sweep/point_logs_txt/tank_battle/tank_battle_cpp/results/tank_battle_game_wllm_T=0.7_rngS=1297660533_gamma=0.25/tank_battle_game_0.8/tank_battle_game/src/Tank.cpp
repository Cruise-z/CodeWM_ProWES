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
 * @brief Constructs a new Tank instance at the specified position.
 * 
 * @param x The initial x-coordinate of the tank
 * @param y The initial y-coordinate of the tank
 */
Tank::Tank(float x, float y) : x_(x), y_(y) {}

/**
 * @brief Moves the tank by the specified delta values.
 * 
 * @param dx The change in x-coordinate
 * @param dy The change in y-coordinate
 */
void Tank::move(float dx, float dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * @return A unique pointer to the newly fired projectile
 */
std::unique_ptr<Projectile> Tank::fire() {
    // Create a projectile at the tank's current position
    // with an initial velocity moving right (positive x direction)
    return std::make_unique<Projectile>(x_, y_);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate
 */
float Tank::get_y() const {
    return y_;
}