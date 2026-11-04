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

#include "Brick.h"

/**
 * @brief Construct a new Brick object with default position and active state
 * 
 * Initializes the brick at position (0, 0) and marks it as active (not destroyed).
 */
Brick::Brick() : x_(0.0f), y_(0.0f), active_(true) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should no longer
 * participate in collision detection or scoring.
 * 
 * @return std::string Status message indicating the result of the destroy operation
 */
std::string Brick::destroy() {
    active_ = false;
    return "Brick destroyed successfully";
}

/**
 * @brief Check if the brick is currently active
 * 
 * @return bool True if the brick is active (not destroyed), false otherwise
 */
bool Brick::isActive() const {
    return active_;
}

/**
 * @brief Get the current x-coordinate of the brick
 * 
 * @return float The x-coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y-coordinate of the brick
 * 
 * @return float The y-coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x The new x-coordinate for the brick
 * @param y The new y-coordinate for the brick
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}