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
/// @brief Interface for the Paddle entity class.

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

#include <string>

/// @brief Paddle class represents the game paddle entity.
class Paddle {
 public:
  /// @brief Default constructor for Paddle.
  Paddle();

  /// @brief Default destructor for Paddle.
  ~Paddle();

  /// @brief Moves the paddle according to its current velocity.
  /// @return String indicating the result of the move operation.
  std::string move();

  /// @brief Sets the position of the paddle.
  /// @param x The x-coordinate of the paddle's position.
  /// @param y The y-coordinate of the paddle's position.
  void setPosition(int x, int y);

  /// @brief Gets the current x-coordinate of the paddle.
  /// @return The x-coordinate of the paddle.
  int getX() const;

  /// @brief Gets the current y-coordinate of the paddle.
  /// @return The y-coordinate of the paddle.
  int getY() const;

  /// @brief Gets the width of the paddle.
  /// @return The width of the paddle.
  int getWidth() const;

  /// @brief Gets the height of the paddle.
  /// @return The height of the paddle.
  int getHeight() const;

 private:
  /// @brief The x-coordinate of the paddle's position.
  int x_;

  /// @brief The y-coordinate of the paddle's position.
  int y_;

  /// @brief The width of the paddle.
  int width_;

  /// @brief The height of the paddle.
  int height_;

  /// @brief The horizontal velocity of the paddle.
  int vx_;

  /// @brief The vertical velocity of the paddle.
  int vy_;
};

#endif  // INCLUDE_PADDLE_H_