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
/// @brief Interface for the Ball domain entity.

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

#include <string>

/// @brief Ball class represents the game ball entity and its behavior.
class Ball {
 public:
  /// @brief Constructs a new Ball object with default position and velocity.
  Ball();

  /// @brief Destroys the Ball object.
  ~Ball();

  /// @brief Moves the ball according to its current velocity.
  void move();

  /// @brief Sets the position of the ball.
  /// @param x The x coordinate of the ball's position.
  /// @param y The y coordinate of the ball's position.
  void setPosition(int x, int y);

  /// @brief Gets the current x position of the ball.
  /// @return The x coordinate of the ball's position.
  int getX() const;

  /// @brief Gets the current y position of the ball.
  /// @return The y coordinate of the ball's position.
  int getY() const;

  /// @brief Sets the velocity of the ball.
  /// @param dx The change in x position per frame.
  /// @param dy The change in y position per frame.
  void setVelocity(int dx, int dy);

  /// @brief Gets the current x velocity of the ball.
  /// @return The x velocity of the ball.
  int getDX() const;

  /// @brief Gets the current y velocity of the ball.
  /// @return The y velocity of the ball.
  int getDY() const;

 private:
  // Ball properties
  int x_;      ///< Current x position of the ball
  int y_;      ///< Current y position of the ball
  int dx_;     ///< Velocity in x direction
  int dy_;     ///< Velocity in y direction
};

#endif  // INCLUDE_BALL_H_