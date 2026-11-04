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
 * @brief Construct a new Brick object with default parameters
 * 
 * Creates a brick with default position at (0, 0), 
 * dimensions of 60x20 units, and sets it as alive.
 */
Brick::Brick()
    : x_(0),
      y_(0),
      width_(60),
      height_(20),
      alive_(true) {}

/**
 * @brief Construct a new Brick object with specified parameters
 * 
 * @param x Initial X position
 * @param y Initial Y position
 * @param width Width of the brick
 * @param height Height of the brick
 */
Brick::Brick(int x, int y, int width, int height)
    : x_(x),
      y_(y),
      width_(width),
      height_(height),
      alive_(true) {}

/**
 * @brief Destroy the brick
 * 
 * Marks the brick as destroyed (not alive). This typically
 * happens when the ball collides with the brick.
 */
void Brick::destroy() {
    alive_ = false;
}

/**
 * @brief Get the current X position of the brick
 * 
 * @return int X coordinate
 */
int Brick::getX() const {
    return x_;
}

/**
 * @brief Get the current Y position of the brick
 * 
 * @return int Y coordinate
 */
int Brick::getY() const {
    return y_;
}

/**
 * @brief Get the width of the brick
 * 
 * @return int Width of the brick
 */
int Brick::getWidth() const {
    return width_;
}

/**
 * @brief Get the height of the brick
 * 
 * @return int Height of the brick
 */
int Brick::getHeight() const {
    return height_;
}

/**
 * @brief Check if the brick is currently alive
 * 
 * @return true if the brick is alive (visible)
 * @return false if the brick is destroyed
 */
bool Brick::isAlive() const {
    return alive_;
}

/**
 * @brief Set the brick's position
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}