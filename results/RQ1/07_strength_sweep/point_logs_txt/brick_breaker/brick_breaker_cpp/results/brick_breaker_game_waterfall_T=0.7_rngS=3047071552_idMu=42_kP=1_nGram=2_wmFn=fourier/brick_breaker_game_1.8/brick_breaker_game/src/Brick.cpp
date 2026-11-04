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

/// @brief Construct a new Brick object
/// @param x Initial x coordinate
/// @param y Initial y coordinate
/// @param width Width of the brick
/// @param height Height of the brick
Brick::Brick(int x, int y, int width, int height) 
    : x_(x), y_(y), width_(width), height_(height), alive_(true) {}

/// @brief Destroy the brick
void Brick::destroy() {
    alive_ = false;
}

/// @brief Check if the brick is still alive
/// @return True if the brick is alive, false otherwise
bool Brick::isAlive() const {
    return alive_;
}

/// @brief Get the current x coordinate
/// @return X coordinate
int Brick::getX() const {
    return x_;
}

/// @brief Get the current y coordinate
/// @return Y coordinate
int Brick::getY() const {
    return y_;
}

/// @brief Get the width of the brick
/// @return Width
int Brick::getWidth() const {
    return width_;
}

/// @brief Get the height of the brick
/// @return Height
int Brick::getHeight() const {
    return height_;
}