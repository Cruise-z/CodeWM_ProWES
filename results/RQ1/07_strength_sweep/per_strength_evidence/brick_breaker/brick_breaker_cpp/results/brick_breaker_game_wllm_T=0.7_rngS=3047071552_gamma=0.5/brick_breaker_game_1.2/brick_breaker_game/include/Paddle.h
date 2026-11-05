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

/// @file include/Paddle.h
/// @brief Header file for the Paddle class that represents the paddle in the Pong game.

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

#include <string>

/// @brief The Paddle class represents the paddle in the Pong game.
class Paddle {
 public:
  /// @brief Constructs a new Paddle object with default position.
  Paddle();

  /// @brief Sets the position of the paddle.
  /// @param x The x-coordinate of the paddle's position.
  /// @param y The y-coordinate of the paddle's position.
  void setPosition(int x, int y);

  /// @brief Gets the x-coordinate of the paddle's position.
  /// @return The x-coordinate of the paddle's position.
  int getX() const;

  /// @brief Gets the y-coordinate of the paddle's position.
  /// @return The y-coordinate of the paddle's position.
  int getY() const;

  /// @brief Moves the paddle left.
  /// @return A string indicating the result of the move operation.
  std::string moveLeft();

  /// @brief Moves the paddle right.
  /// @return A string indicating the result of the move operation.
  std::string moveRight();

 private:
  /// @brief The x-coordinate of the paddle's position.
  int x_;

  /// @brief The y-coordinate of the paddle's position.
  int y_;

  /// @brief The width of the paddle.
  static constexpr int kWidth = 100;

  /// @brief The height of the paddle.
  static constexpr int kHeight = 20;
};

#endif  // INCLUDE_PADDLE_H_