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
 * Initializes the brick at position (0, 0) and sets it as active (not destroyed).
 */
Brick::Brick() 
    : x_(0.0f), 
      y_(0.0f), 
      width_(50.0f),
      height_(20.0f),
      destroyed_(false) {}

/**
 * @brief Checks if the brick has been destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroys the brick
 * 
 * Marks the brick as destroyed. This method should be called when the brick
 * is hit by the ball.
 * 
 * @return std::string Status message indicating result of destruction operation
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}

/**
 * @brief Gets the current x-coordinate of the brick's position
 * 
 * @return float The x-coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Gets the current y-coordinate of the brick's position
 * 
 * @return float The y-coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Sets the brick's position to the specified coordinates
 * 
 * @param x The new x-coordinate for the brick
 * @param y The new y-coordinate for the brick
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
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