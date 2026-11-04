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
 * @brief Constructs a new Tank instance at the origin.
 * 
 * Initializes the tank at position (0, 0) with default orientation.
 */
Tank::Tank() : x_(0.0f), y_(0.0f), vx_(0.0f), vy_(0.0f), angle_(0.0f) {}

/**
 * @brief Constructs a new Tank instance at specified position.
 * 
 * @param x Initial x-coordinate of the tank
 * @param y Initial y-coordinate of the tank
 */
Tank::Tank(float x, float y) : x_(x), y_(y), vx_(0.0f), vy_(0.0f), angle_(0.0f) {}

/**
 * @brief Moves the tank in the current direction.
 * 
 * Updates the tank's position based on its current velocity and orientation.
 */
void Tank::move() {
    x_ += vx_;
    y_ += vy_;
}

/**
 * @brief Fires a projectile from the tank.
 * 
 * Creates and returns a new projectile with appropriate initial position
 * and velocity based on the tank's current orientation.
 * 
 * @return A new Projectile instance
 */
Projectile Tank::fire() {
    // For simplicity, we'll fire in the direction the tank is facing
    // with a fixed speed
    float projectile_vx = vx_ + 5.0f * cos(angle_);
    float projectile_vy = vy_ + 5.0f * sin(angle_);
    
    return Projectile(x_, y_, projectile_vx, projectile_vy);
}

/**
 * @brief Gets the current x-coordinate of the tank.
 * 
 * @return The x-coordinate of the tank
 */
float Tank::get_x() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the tank.
 * 
 * @return The y-coordinate of the tank
 */
float Tank::get_y() const {
    return y_;
}