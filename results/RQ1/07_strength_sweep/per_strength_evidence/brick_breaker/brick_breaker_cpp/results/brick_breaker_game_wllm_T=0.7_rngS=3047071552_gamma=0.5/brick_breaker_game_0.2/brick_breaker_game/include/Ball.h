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
  /// @brief Constructs a new Ball object with default position and velocity.
  Ball();

  /// @brief Destroys the Ball object.
  ~Ball();

  /// @brief Moves the ball according to its current velocity.
  void move();

  /// @brief Sets the position of the ball.
  /// @param x X coordinate of the ball.
  /// @param y Y coordinate of the ball.
  void setPosition(int x, int y);

  /// @brief Gets the current X position of the ball.
  /// @return X coordinate of the ball.
  int getX() const;

  /// @brief Gets the current Y position of the ball.
  /// @return Y coordinate of the ball.
  int getY() const;

  /// @brief Sets the velocity of the ball.
  /// @param dx Change in X position per move.
  /// @param dy Change in Y position per move.
  void setVelocity(int dx, int dy);

  /// @brief Gets the current X velocity of the ball.
  /// @return X velocity of the ball.
  int getDX() const;

  /// @brief Gets the current Y velocity of the ball.
  /// @return Y velocity of the ball.
  int getDY() const;

 private:
  // Ball properties
  int x_;      ///< Current X position of the ball.
  int y_;      ///< Current Y position of the ball.
  int dx_;     ///< Velocity in X direction.
  int dy_;     ///< Velocity in Y direction.
};

#endif  // INCLUDE_BALL_H_