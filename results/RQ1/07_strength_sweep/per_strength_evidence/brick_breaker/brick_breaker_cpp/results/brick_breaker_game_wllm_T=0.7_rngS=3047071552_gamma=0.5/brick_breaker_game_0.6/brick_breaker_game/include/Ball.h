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
/// @brief Interface for the Ball entity class.

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <string>

/// @brief Ball class represents the game ball entity.
class Ball {
 public:
  /// @brief Default constructor for Ball.
  Ball();

  /// @brief Default destructor for Ball.
  ~Ball();

  /// @brief Moves the ball according to its current velocity.
  /// @return String indicating the result of the move operation.
  std::string move();

  /// @brief Sets the position of the ball.
  /// @param x The x-coordinate of the ball's position.
  /// @param y The y-coordinate of the ball's position.
  void setPosition(int x, int y);

  /// @brief Gets the current x-coordinate of the ball.
  /// @return The x-coordinate of the ball.
  int getX() const;

  /// @brief Gets the current y-coordinate of the ball.
  /// @return The y-coordinate of the ball.
  int getY() const;

 private:
  /// @brief The x-coordinate of the ball's position.
  int x_;

  /// @brief The y-coordinate of the ball's position.
  int y_;

  /// @brief The horizontal velocity of the ball.
  int vx_;

  /// @brief The vertical velocity of the ball.
  int vy_;
};

#endif  // INCLUDE_BALL_H_