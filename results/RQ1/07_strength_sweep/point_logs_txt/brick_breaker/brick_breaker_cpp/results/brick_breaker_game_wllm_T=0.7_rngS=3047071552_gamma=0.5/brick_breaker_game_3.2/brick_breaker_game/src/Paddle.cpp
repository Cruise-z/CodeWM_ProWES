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

/// @brief Constructs a new Paddle instance with default position
Paddle::Paddle() : position_({0, 0}) {}

/// @brief Moves the paddle to the left
void Paddle::moveLeft() {
  position_.first -= 10;  // Move left by 10 units
}

/// @brief Moves the paddle to the right
void Paddle::moveRight() {
  position_.first += 10;  // Move right by 10 units
}

/// @brief Sets the position of the paddle
/// @param position New position as (x, y) pair
void Paddle::setPosition(std::pair<int, int> position) {
  position_ = position;
}

/// @brief Gets the current position of the paddle
/// @return Position as (x, y) pair
std::pair<int, int> Paddle::getPosition() const {
  return position_;
}