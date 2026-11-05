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
 * @brief Construct a new Brick object with default position and size
 */
Brick::Brick() 
    : x_(300.0f), 
      y_(100.0f), 
      width_(80.0f), 
      height_(30.0f), 
      destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() {}

/**
 * @brief Destroy the brick
 * 
 * This method marks the brick as destroyed. Once destroyed, 
 * the brick should no longer be rendered or considered in collisions.
 * 
 * @return std::string Status message of the destroy operation
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}

/**
 * @brief Check if the brick is currently destroyed
 * 
 * @return true if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float The X coordinate of the brick's position
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float The Y coordinate of the brick's position
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x The new X coordinate
 * @param y The new Y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float The width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float The height of the brick
 */
float Brick::getHeight() const {
    return height_;
}