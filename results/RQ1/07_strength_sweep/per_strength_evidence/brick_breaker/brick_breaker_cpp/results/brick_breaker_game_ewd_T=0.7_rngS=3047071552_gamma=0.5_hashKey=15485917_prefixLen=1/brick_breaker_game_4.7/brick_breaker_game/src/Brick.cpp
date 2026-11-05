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
#include <iostream>

/**
 * @brief Construct a new Brick object with default parameters
 * 
 * Creates a brick with default position at (0, 0), width of 50 units,
 * height of 20 units, and not destroyed.
 */
Brick::Brick() 
    : x_(0.0),
      y_(0.0),
      width_(50.0),
      height_(20.0),
      destroyed_(false) {}

/**
 * @brief Construct a new Brick object with custom parameters
 * 
 * @param x Initial X coordinate of the top-left corner
 * @param y Initial Y coordinate of the top-left corner
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(double x, double y, double width, double height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      destroyed_(false) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should no longer
 * participate in collision detection or rendering.
 * 
 * @return std::string Status message
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return bool True if the brick is destroyed, false otherwise
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Get the current X position of the brick
 * 
 * @return double X coordinate of the top-left corner
 */
double Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return double Y coordinate of the top-left corner
 */
double Brick::getY() const {
    return y_;
}

/**
 * @brief Get the brick's width
 * 
 * @return double Width value
 */
double Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the brick's height
 * 
 * @return double Height value
 */
double Brick::getHeight() const {
    return height_;
}

/**
 * @brief Set the brick's position
 * 
 * @param x New X coordinate of the top-left corner
 * @param y New Y coordinate of the top-left corner
 */
void Brick::setPosition(double x, double y) {
    x_ = x;
    y_ = y;
}