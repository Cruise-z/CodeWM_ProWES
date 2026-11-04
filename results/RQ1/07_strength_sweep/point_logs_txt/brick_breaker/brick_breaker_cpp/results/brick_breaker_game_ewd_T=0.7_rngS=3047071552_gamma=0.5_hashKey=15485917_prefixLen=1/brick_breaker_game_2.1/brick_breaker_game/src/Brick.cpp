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
 * @brief Constructs a new Brick object with default position and state
 * 
 * Initializes the brick at a default position and marks it as active.
 */
Brick::Brick() : x_(100), y_(100), width_(80), height_(20), active_(true) {}

/**
 * @brief Destroys the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should no longer
 * participate in collision detection or rendering.
 * 
 * @return std::string Status message indicating the result of the destroy operation
 */
std::string Brick::destroy() {
    active_ = false;
    return "Brick destroyed successfully";
}

/**
 * @brief Sets the position of the brick
 * 
 * @param x X coordinate of the brick's new position
 * @param y Y coordinate of the brick's new position
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current X position of the brick
 * 
 * @return int The X coordinate of the brick's position
 */
int Brick::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the brick
 * 
 * @return int The Y coordinate of the brick's position
 */
int Brick::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the brick
 * 
 * @return int The width of the brick in pixels
 */
int Brick::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the brick
 * 
 * @return int The height of the brick in pixels
 */
int Brick::getHeight() const {
    return height_;
}

/**
 * @brief Checks if the brick is currently active
 * 
 * @return bool True if the brick is active, false if it has been destroyed
 */
bool Brick::isActive() const {
    return active_;
}