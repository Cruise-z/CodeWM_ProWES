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

#ifndef INCLUDE_BALL_H_
#define INCLUDE_BALL_H_

/// @brief Ball entity in the game
class Ball {
 public:
  /// @brief Default constructor
  Ball();

  /// @brief Move the ball according to its current velocity
  void move();

  /// @brief Get the current X position of the ball
  /// @return X position of the ball
  float getPositionX() const;

  /// @brief Get the current Y position of the ball
  /// @return Y position of the ball
  float getPositionY() const;

  /// @brief Set the position of the ball
  /// @param x New X position
  /// @param y New Y position
  void setPosition(float x, float y);

 private:
  /// @brief Current X position of the ball
  float x_;

  /// @brief Current Y position of the ball
  float y_;

  /// @brief Velocity in X direction
  float velocity_x_;

  /// @brief Velocity in Y direction
  float velocity_y_;
};

#endif  // INCLUDE_BALL_H_