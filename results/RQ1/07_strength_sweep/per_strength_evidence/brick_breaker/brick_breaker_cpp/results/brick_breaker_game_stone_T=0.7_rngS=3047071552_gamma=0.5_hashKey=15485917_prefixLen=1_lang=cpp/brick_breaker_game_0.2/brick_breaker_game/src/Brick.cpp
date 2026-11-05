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
 * @brief Construct a new Brick object with default properties
 * 
 * Creates a brick with default position at (0, 0), width of 80.0f,
 * height of 20.0f, and not destroyed.
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(80.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with custom properties
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Brick width
 * @param height Brick height
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Get the current X position of the brick
 * 
 * @return float X coordinate
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return float Y coordinate
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float Brick width
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float Brick height
 */
float Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick has been destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is still active
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Set the position of the brick
 * 
 * @param x New X position
 * @param y New Y position
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick
 * should not be rendered or participate in collision detection.
 */
void Brick::destroy() {
    destroyed_ = true;
}