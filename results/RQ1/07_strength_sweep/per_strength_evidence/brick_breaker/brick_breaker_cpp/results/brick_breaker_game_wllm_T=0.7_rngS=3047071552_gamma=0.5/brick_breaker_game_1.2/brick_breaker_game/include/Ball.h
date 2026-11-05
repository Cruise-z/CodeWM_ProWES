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

/// @file include/Ball.h
/// @brief Header file for the Ball class that represents the ball in the Pong game.

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <string>

/// @brief The Ball class represents the ball in the Pong game.
class Ball {
 public:
  /// @brief Constructs a new Ball object with default position and velocity.
  Ball();

  /// @brief Sets the position of the ball.
  /// @param x The x-coordinate of the ball's position.
  /// @param y The y-coordinate of the ball's position.
  void setPosition(int x, int y);

  /// @brief Gets the x-coordinate of the ball's position.
  /// @return The x-coordinate of the ball's position.
  int getX() const;

  /// @brief Gets the y-coordinate of the ball's position.
  /// @return The y-coordinate of the ball's position.
  int getY() const;

  /// @brief Moves the ball according to its current velocity.
  /// @return A string indicating the result of the move operation.
  std::string move();

 private:
  /// @brief The x-coordinate of the ball's position.
  int x_;

  /// @brief The y-coordinate of the ball's position.
  int y_;

  /// @brief The x-component of the ball's velocity.
  int velocity_x_;

  /// @brief The y-component of the ball's velocity.
  int velocity_y_;
};

#endif  // INCLUDE_BALL_H_