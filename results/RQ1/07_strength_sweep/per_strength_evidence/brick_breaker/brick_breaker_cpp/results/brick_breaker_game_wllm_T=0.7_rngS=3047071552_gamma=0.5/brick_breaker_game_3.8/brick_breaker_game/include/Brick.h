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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

#include <utility>

/// @brief Represents a brick in the game that can be destroyed
class Brick {
 public:
  /// @brief Constructs a new Brick instance with default position and alive status
  Brick();

  /// @brief Destroys the brick
  void destroy();

  /// @brief Sets the position of the brick
  /// @param position New position as (x, y) pair
  void setPosition(const std::pair<int, int>& position);

  /// @brief Gets the current position of the brick
  /// @return Position as (x, y) pair
  std::pair<int, int> getPosition() const;

  /// @brief Checks if the brick is still alive
  /// @return True if the brick is alive, false otherwise
  bool isAlive() const;

  /// @brief Gets the width of the brick
  /// @return Width of the brick
  int getWidth() const;

  /// @brief Gets the height of the brick
  /// @return Height of the brick
  int getHeight() const;

 private:
  /// @brief Current position of the brick
  std::pair<int, int> position_;

  /// @brief Whether the brick is currently alive
  bool is_alive_;

  /// @brief Width of the brick
  static constexpr int kWidth = 80;

  /// @brief Height of the brick
  static constexpr int kHeight = 30;
};

#endif  // INCLUDE_BRICK_H_