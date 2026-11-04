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

/// @brief Represents the ball in the game
class Ball {
 public:
  /// @brief Constructs a new Ball instance with default position and velocity
  Ball();

  /// @brief Moves the ball according to its current velocity
  void move();

  /// @brief Sets the position of the ball
  /// @param position New position as (x, y) pair
  void setPosition(const std::pair<int, int>& position);

  /// @brief Gets the current position of the ball
  /// @return Position as (x, y) pair
  std::pair<int, int> getPosition() const;

  /// @brief Sets the velocity of the ball
  /// @param velocity New velocity as (dx, dy) pair
  void setVelocity(const std::pair<int, int>& velocity);

  /// @brief Gets the current velocity of the ball
  /// @return Velocity as (dx, dy) pair
  std::pair<int, int> getVelocity() const;

 private:
  /// @brief Current position of the ball
  std::pair<int, int> position_;

  /// @brief Current velocity of the ball
  std::pair<int, int> velocity_;
};

#endif  // INCLUDE_BALL_H_