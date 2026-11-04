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

/// @brief Constructs a new Brick instance with default position and alive status
Brick::Brick() : position_({0, 0}), is_alive_(true) {}

/// @brief Destroys the brick
void Brick::destroy() {
  is_alive_ = false;
}

/// @brief Sets the position of the brick
/// @param position New position as (x, y) pair
void Brick::setPosition(std::pair<int, int> position) {
  position_ = position;
}

/// @brief Gets the current position of the brick
/// @return Position as (x, y) pair
std::pair<int, int> Brick::getPosition() const {
  return position_;
}

/// @brief Checks if the brick is still alive
/// @return True if the brick is alive, false otherwise
bool Brick::isAlive() const {
  return is_alive_;
}