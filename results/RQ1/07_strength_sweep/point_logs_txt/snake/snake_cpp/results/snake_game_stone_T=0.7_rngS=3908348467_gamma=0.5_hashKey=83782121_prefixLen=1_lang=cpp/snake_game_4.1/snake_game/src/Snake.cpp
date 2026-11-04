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

#include "Snake.h"

/**
 * @brief Construct a new Snake object
 * 
 * Initializes the snake at position (0, 0)
 */
Snake::Snake()
    : x_(0),
      y_(0),
      length_(1) {
}

/**
 * @brief Destroy the Snake object
 */
Snake::~Snake() = default;

/**
 * @brief Move the snake by specified offset
 * 
 * @param dx horizontal movement offset
 * @param dy vertical movement offset
 */
void Snake::move(int dx, int dy) {
    x_ += dx;
    y_ += dy;
}

/**
 * @brief Grow the snake by adding a segment
 * 
 * This method adds a new segment to the snake's body.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Get the current x position of the snake's head
 * 
 * @return int the x coordinate
 */
int Snake::getX() const {
    return x_;
}

/**
 * @brief Get the current y position of the snake's head
 * 
 * @return int the y coordinate
 */
int Snake::getY() const {
    return y_;
}

/**
 * @brief Set the snake's position
 * 
 * @param x the new x coordinate
 * @param y the new y coordinate
 */
void Snake::setPosition(int x, int y) {
    x_ = x;
    y_ = y;
}