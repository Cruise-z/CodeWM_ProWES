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
 * @brief Construct a new Brick object with default position
 */
Brick::Brick() : x_(0), y_(0), destroyed_(false) {}

/**
 * @brief Destroy the Brick object
 */
Brick::~Brick() = default;

/**
 * @brief Set the brick's position
 * 
 * @param x X coordinate of the brick's position
 * @param y Y coordinate of the brick's position
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Get the brick's current X position
 * 
 * @return int Current X position
 */
int Brick::getX() const {
    return x_;
}

/**
 * @brief Get the brick's current Y position
 * 
 * @return int Current Y position
 */
int Brick::getY() const {
    return y_;
}

/**
 * @brief Get the brick's width
 * 
 * @return int Width of the brick
 */
int Brick::getWidth() const {
    return WIDTH_;
}

/**
 * @brief Get the brick's height
 * 
 * @return int Height of the brick
 */
int Brick::getHeight() const {
    return HEIGHT_;
}

/**
 * @brief Check if the brick is destroyed
 * 
 * @return true if the brick is destroyed
 * @return false if the brick is active
 */
bool Brick::isDestroyed() const {
    return destroyed_;
}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 */
void Brick::destroy() {
    destroyed_ = true;
}