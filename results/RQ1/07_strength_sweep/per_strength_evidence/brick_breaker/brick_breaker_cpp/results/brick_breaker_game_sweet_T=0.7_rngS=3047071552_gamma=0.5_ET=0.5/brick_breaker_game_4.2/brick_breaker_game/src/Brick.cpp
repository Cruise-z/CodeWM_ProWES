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
 * @brief Construct a new Brick object with default position and alive state
 */
Brick::Brick()
    : x_(0),
      y_(0),
      alive_(true) {}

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
 * @brief Set the position of the brick
 * 
 * @param x New X coordinate
 * @param y New Y coordinate
 */
void Brick::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}

/**
 * @brief Check if the brick is currently alive
 * 
 * @return true if the brick is alive
 * @return false if the brick is destroyed
 */
bool Brick::isAlive() const {
    return alive_;
}

/**
 * @brief Destroy the brick
 * 
 * This function marks the brick as destroyed, making it no longer active
 * in the game.
 */
void Brick::destroy() {
    alive_ = false;
}