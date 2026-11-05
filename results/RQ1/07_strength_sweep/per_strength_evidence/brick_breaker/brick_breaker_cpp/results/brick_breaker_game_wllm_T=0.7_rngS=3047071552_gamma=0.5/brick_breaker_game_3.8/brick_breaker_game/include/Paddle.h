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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

#include <utility>

/// @brief Represents the paddle in the game that is controlled by the player
class Paddle {
 public:
  /// @brief Constructs a new Paddle instance with default position
  Paddle();

  /// @brief Moves the paddle left
  void moveLeft();

  /// @brief Moves the paddle right
  void moveRight();

  /// @brief Sets the position of the paddle
  /// @param position New position as (x, y) pair
  void setPosition(const std::pair<int, int>& position);

  /// @brief Gets the current position of the paddle
  /// @return Position as (x, y) pair
  std::pair<int, int> getPosition() const;

  /// @brief Gets the width of the paddle
  /// @return Width of the paddle
  int getWidth() const;

  /// @brief Gets the height of the paddle
  /// @return Height of the paddle
  int getHeight() const;

 private:
  /// @brief Current position of the paddle
  std::pair<int, int> position_;

  /// @brief Width of the paddle
  static constexpr int kWidth = 100;

  /// @brief Height of the paddle
  static constexpr int kHeight = 20;
};

#endif  // INCLUDE_PADDLE_H_