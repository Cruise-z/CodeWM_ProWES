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
  /// @param x X coordinate of the ball's position.
  /// @param y Y coordinate of the ball's position.
  void setPosition(float x, float y);

  /// @brief Sets the velocity of the ball.
  /// @param dx Change in X position per frame.
  /// @param dy Change in Y position per frame.
  void setVelocity(float dx, float dy);

  /// @brief Gets the current X position of the ball.
  /// @return X coordinate of the ball's position.
  float getX() const;

  /// @brief Gets the current Y position of the ball.
  /// @return Y coordinate of the ball's position.
  float getY() const;

  /// @brief Gets the current X velocity of the ball.
  /// @return Change in X position per frame.
  float getDx() const;

  /// @brief Gets the current Y velocity of the ball.
  /// @return Change in Y position per frame.
  float getDy() const;

 private:
  // Ball properties
  float x_;      ///< Current X position of the ball.
  float y_;      ///< Current Y position of the ball.
  float dx_;     ///< Change in X position per frame.
  float dy_;     ///< Change in Y position per frame.
};

#endif  // INCLUDE_BALL_H_