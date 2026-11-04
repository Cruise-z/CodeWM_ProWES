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
 * @brief Constructs a new Brick object with default position and intact state
 * 
 * Initializes the brick at position (0, 0) and marks it as intact.
 */
Brick::Brick() : x_(0), y_(0), destroyed_(false) {}

/**
 * @brief Sets the position of the brick
 * 
 * @param x X coordinate of the brick's position
 * @param y Y coordinate of the brick's position
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Gets the current X position of the brick
 * 
 * @return int X coordinate of the brick's position
 */
int Brick::getX() const {
    return x_;
}

/**
 * @brief Gets the current Y position of the brick
 * 
 * @return int Y coordinate of the brick's position
 */
int Brick::getY() const {
    return y_;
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
 * @brief Destroys the brick
 * 
 * Marks the brick as destroyed. Once destroyed, the brick cannot be revived.
 * 
 * @return std::string Status message indicating successful destruction
 */
std::string Brick::destroy() {
    destroyed_ = true;
    return "Brick destroyed successfully";
}