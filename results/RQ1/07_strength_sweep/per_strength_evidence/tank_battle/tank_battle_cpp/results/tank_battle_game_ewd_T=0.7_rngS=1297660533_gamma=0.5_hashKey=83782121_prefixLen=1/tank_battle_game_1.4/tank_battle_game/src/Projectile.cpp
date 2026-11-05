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
 */
Projectile::Projectile() : x_(0.0f), y_(0.0f) {}

/**
 * @brief Destroy the Projectile object
 */
Projectile::~Projectile() = default;

/**
 * @brief Move the projectile
 * 
 * This method handles the projectile's movement logic.
 */
void Projectile::move() {
    // Simple movement logic - move up by 1 unit
    y_ += 1.0f;
}

/**
 * @brief Check for collision with another entity
 * 
 * @param other The entity to check collision against
 * @return true if collision occurs, false otherwise
 */
bool Projectile::checkCollision(const Tank& other) const {
    float other_x, other_y;
    other.getPosition(other_x, other_y);
    
    // Simple collision detection: check if positions are equal
    return (x_ == other_x && y_ == other_y);
}

/**
 * @brief Set the projectile's position
 * 
 * @param x X coordinate of the projectile's position
 * @param y Y coordinate of the projectile's position
 */
void Projectile::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the projectile's position
 * 
 * @param x Reference to store the X coordinate
 * @param y Reference to store the Y coordinate
 */
void Projectile::getPosition(float& x, float& y) const {
    x = x_;
    y = y_;
}