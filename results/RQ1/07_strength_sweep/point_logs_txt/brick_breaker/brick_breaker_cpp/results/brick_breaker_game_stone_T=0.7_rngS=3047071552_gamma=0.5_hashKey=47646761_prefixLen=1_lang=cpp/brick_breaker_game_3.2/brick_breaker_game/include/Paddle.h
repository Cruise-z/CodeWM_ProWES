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

/// @brief Paddle class represents the player paddle entity
class Paddle {
 public:
  /// @brief Default constructor initializes paddle at position (0, 0)
  Paddle();

  /// @brief Set the position of the paddle
  /// @param x X coordinate
  /// @param y Y coordinate
  void setPosition(int x, int y);

  /// @brief Get the current position of the paddle
  /// @return std::pair<int, int> representing (x, y) coordinates
  std::pair<int, int> getPosition() const;

  /// @brief Move the paddle to the left
  void moveLeft();

  /// @brief Move the paddle to the right
  void moveRight();

 private:
  /// @brief Current position of the paddle
  std::pair<int, int> position_;

  /// @brief Width of the paddle
  static constexpr int kWidth = 60;

  /// @brief Height of the paddle
  static constexpr int kHeight = 10;
};

#endif  // INCLUDE_PADDLE_H_