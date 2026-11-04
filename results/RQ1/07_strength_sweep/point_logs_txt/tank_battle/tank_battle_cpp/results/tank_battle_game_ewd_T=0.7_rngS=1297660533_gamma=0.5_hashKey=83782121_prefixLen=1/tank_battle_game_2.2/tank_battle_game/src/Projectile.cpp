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

/**
 * @brief Construct a new Projectile object
 */
Projectile::Projectile()
    : position_x_(0.0),
      position_y_(0.0),
      direction_(0.0),
      speed_(1.0),
      active_(true) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() {
    // No dynamic memory management needed for simple members
}

/**
 * @brief Move the projectile to a new position
 * 
 * This method updates the projectile's position based on its current direction and speed.
 */
void Projectile::move() {
    if (!active_) return;
    
    // Update position based on direction and speed
    position_x_ += speed_ * cos(direction_);
    position_y_ += speed_ * sin(direction_);
}

/**
 * @brief Check if the projectile has collided with something
 * 
 * This method determines whether the projectile has collided with an obstacle or target.
 * 
 * @return true if a collision occurred
 * @return false if no collision occurred
 */
bool Projectile::check_collision() {
    // For simplicity, assume collision if projectile moves beyond a certain distance
    // In a real implementation, this would check against obstacles or targets
    const double max_distance = 100.0;
    const double distance = sqrt(position_x_ * position_x_ + position_y_ * position_y_);
    
    if (distance > max_distance) {
        active_ = false;
        return true;
    }
    
    // For this basic implementation, we'll simulate a collision randomly
    // In a real game, this would check against actual game objects
    static int collision_counter = 0;
    collision_counter++;
    return (collision_counter % 50 == 0); // Every 50 moves, simulate collision
}

/**
 * @brief Set the projectile's position
 * 
 * @param x X coordinate
 * @param y Y coordinate
 */
void Projectile::set_position(double x, double y) {
    position_x_ = x;
    position_y_ = y;
}

/**
 * @brief Set the projectile's direction
 * 
 * @param direction Direction in radians
 */
void Projectile::set_direction(double direction) {
    direction_ = direction;
}

/**
 * @brief Set the projectile's speed
 * 
 * @param speed Speed value
 */
void Projectile::set_speed(double speed) {
    speed_ = speed;
}