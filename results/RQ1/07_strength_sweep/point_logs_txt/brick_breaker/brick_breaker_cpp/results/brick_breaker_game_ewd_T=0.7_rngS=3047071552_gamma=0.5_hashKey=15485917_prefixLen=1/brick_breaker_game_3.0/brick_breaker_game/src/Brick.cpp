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
 * 
 * Default position is (0, 0), default width is 50, and default height is 20.
 * The brick is initially not destroyed.
 */
Brick::Brick() 
    : x_(0.0f), y_(0.0f), width_(50.0f), height_(20.0f), destroyed_(false) {}

/**
 * @brief Construct a new Brick object with specified position and size
 * 
 * @param x Initial x coordinate
 * @param y Initial y coordinate
 * @param width Width of the brick
 * @param height Height of the brick
 * The brick is initially not destroyed.
 */
Brick::Brick(float x, float y, float width, float height)
    : x_(x), y_(y), width_(width), height_(height), destroyed_(false) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick should no longer be rendered or considered in collisions.
 * 
 * @return std::string Status message indicating the result of the destroy operation
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}

/**
 * @brief Get the current x position of the brick
 * 
 * @return float Current x coordinate
 */
float Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the brick
 * 
 * @return float Current y coordinate
 */
float Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return float Width of the brick
 */
float Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return float Height of the brick
 */
float Brick::getHeight() const {
    return height_;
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
 * @brief Set the position of the brick
 * 
 * @param x New x coordinate
 * @param y New y coordinate
 */
void Brick::setPosition(float x, float y) {
    x_ = x;
    y_ = y;
}