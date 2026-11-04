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

#include "Paddle.h"

/**
 * @brief Constructs a new Paddle object with default position.
 */
Paddle::Paddle()
    : x_(200) {}  // Default x position in the middle of the screen

/**
 * @brief Moves the paddle to the left.
 * 
 * Updates the paddle's x position to move it leftward.
 */
void Paddle::moveLeft() {
  // Move paddle left by 10 pixels
  x_ -= 10;
}

/**
 * @brief Moves the paddle to the right.
 * 
 * Updates the paddle's x position to move it rightward.
 */
void Paddle::moveRight() {
  // Move paddle right by 10 pixels
  x_ += 10;
}

/**
 * @brief Sets the paddle's position.
 * 
 * @param x The new x coordinate
 */
void Paddle::setPosition(int x) {
  x_ = x;
}

/**
 * @brief Gets the paddle's current x position.
 * 
 * @return The x coordinate of the paddle
 */
int Paddle::getPositionX() const {
  return x_;
}