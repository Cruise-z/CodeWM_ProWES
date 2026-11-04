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

/// @file include/Collision.h
/// @brief Interface for the Collision detection and response rules.

#ifndef INCLUDE_COLLISION_H_
#define INCLUDE_COLLISION_H_

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/// @brief Collision class handles collision detection and response logic.
class Collision {
 public:
  /// @brief Constructs a new Collision object.
  Collision();

  /// @brief Destroys the Collision object.
  ~Collision();

  /// @brief Detects collision between ball and paddle.
  /// @param ball The ball entity.
  /// @param paddle The paddle entity.
  /// @return True if collision occurs, false otherwise.
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /// @brief Detects collision between ball and brick.
  /// @param ball The ball entity.
  /// @param brick The brick entity.
  /// @return True if collision occurs, false otherwise.
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  // Collision detection parameters
  static constexpr float kBallRadius = 10.0f;     ///< Radius of the ball
  static constexpr float kPaddleWidth = 100.0f;   ///< Width of the paddle
  static constexpr float kPaddleHeight = 20.0f;   ///< Height of the paddle
  static constexpr float kBrickWidth = 80.0f;     ///< Width of the brick
  static constexpr float kBrickHeight = 30.0f;    ///< Height of the brick
};

#endif  // INCLUDE_COLLISION_H_