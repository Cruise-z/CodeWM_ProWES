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
  /// @param x The x-coordinate of the ball's position.
  /// @param y The y-coordinate of the ball's position.
  void setPosition(float x, float y);

  /// @brief Gets the x-coordinate of the ball's position.
  /// @return The x-coordinate of the ball's position.
  float getX() const;

  /// @brief Gets the y-coordinate of the ball's position.
  /// @return The y-coordinate of the ball's position.
  float getY() const;

  /// @brief Sets the velocity of the ball.
  /// @param dx The change in x-coordinate per frame.
  /// @param dy The change in y-coordinate per frame.
  void setVelocity(float dx, float dy);

  /// @brief Gets the x-component of the ball's velocity.
  /// @return The x-component of the ball's velocity.
  float getDX() const;

  /// @brief Gets the y-component of the ball's velocity.
  /// @return The y-component of the ball's velocity.
  float getDY() const;

 private:
  // Ball properties
  float x_;      ///< X-coordinate of the ball's position
  float y_;      ///< Y-coordinate of the ball's position
  float dx_;     ///< Change in x per frame
  float dy_;     ///< Change in y per frame
};

#endif  // INCLUDE_BALL_H_