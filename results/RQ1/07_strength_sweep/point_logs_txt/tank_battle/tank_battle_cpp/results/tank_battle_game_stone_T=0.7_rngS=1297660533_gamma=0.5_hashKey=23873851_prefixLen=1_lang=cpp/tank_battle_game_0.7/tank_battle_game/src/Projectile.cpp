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
 * @brief Construct a new Projectile object
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param dx Velocity in x direction
 * @param dy Velocity in y direction
 */
Projectile::Projectile(float x, float y, float dx, float dy)
    : x_(x), y_(y), dx_(dx), dy_(dy) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile based on its velocity
 * 
 * Updates the projectile's position by adding its velocity components
 * to its current coordinates.
 */
void Projectile::move() {
    x_ += dx_;
    y_ += dy_;
}

/**
 * @brief Check if the projectile collides with an obstacle
 * 
 * Determines whether the projectile has collided with an obstacle
 * at the specified position.
 * 
 * @param obstacle_x X coordinate of the obstacle
 * @param obstacle_y Y coordinate of the obstacle
 * @return true If collision occurs
 * @return false If no collision occurs
 */
bool Projectile::check_collision(float obstacle_x, float obstacle_y) const {
    // Simple collision detection: check if projectile is at obstacle position
    // In a more complex game, this might involve radius checks or bounding boxes
    return (x_ == obstacle_x && y_ == obstacle_y);
}

/**
 * @brief Get the current x coordinate of the projectile
 * 
 * @return float Current x coordinate
 */
float Projectile::getX() const {
    return x_;
}

/**
 * @brief Get the current y coordinate of the projectile
 * 
 * @return float Current y coordinate
 */
float Projectile::getY() const {
    return y_;
}