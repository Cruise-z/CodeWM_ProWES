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
#include <algorithm>

/**
 * @brief Constructs a new Brick object with default properties
 * 
 * Initializes the brick at position (0, 0) with default dimensions
 * and sets it as not destroyed.
 */
Brick::Brick()
    : x_(0.0f), y_(0.0f), width_(20.0f), height_(10.0f), destroyed_(false) {}

/**
 * @brief Gets the current X position of the brick
 * 
 * @return float The X coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the brick
 * 
 * @return float The Y coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Gets the width of the brick
 * 
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Gets the height of the brick
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Sets the position of the brick
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Checks if the brick is destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Marks the brick as destroyed
 * 
 * This method sets the destroyed flag to true, indicating that the brick
 * has been hit and should no longer be active in the game.
 * 
 * @return std::string Status message indicating successful destruction
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}