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

#include <utility>

/// @brief Ball class represents the game ball entity
class Ball {
 public:
  /// @brief Default constructor initializes ball at position (0, 0)
  Ball();

  /// @brief Set the position of the ball
  /// @param x X coordinate
  /// @param y Y coordinate
  void setPosition(int x, int y);

  /// @brief Get the current position of the ball
  /// @return std::pair<int, int> representing (x, y) coordinates
  std::pair<int, int> getPosition() const;

  /// @brief Move the ball according to its velocity
  /// @return std::pair<int, int> new position after movement
  std::pair<int, int> move();

  /// @brief Set the velocity of the ball
  /// @param dx Change in x position per move
  /// @param dy Change in y position per move
  void setVelocity(int dx, int dy);

  /// @brief Get the current velocity of the ball
  /// @return std::pair<int, int> representing (dx, dy) velocity
  std::pair<int, int> getVelocity() const;

 private:
  /// @brief Current position of the ball
  std::pair<int, int> position_;

  /// @brief Velocity of the ball
  std::pair<int, int> velocity_;
};

#endif  // INCLUDE_BALL_H_