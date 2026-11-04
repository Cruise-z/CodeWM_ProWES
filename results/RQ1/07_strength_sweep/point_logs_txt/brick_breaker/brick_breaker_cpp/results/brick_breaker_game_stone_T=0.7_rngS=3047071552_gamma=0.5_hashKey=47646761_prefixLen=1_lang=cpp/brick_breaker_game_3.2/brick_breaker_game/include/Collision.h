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

#ifndef INCLUDE_COLLISION_H_
#define INCLUDE_COLLISION_H_

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/// @brief Collision class handles collision detection between game objects
class Collision {
 public:
  /// @brief Default constructor
  Collision();

  /// @brief Detect collision between ball and paddle
  /// @param ball Ball object
  /// @param paddle Paddle object
  /// @return true if collision detected, false otherwise
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /// @brief Detect collision between ball and brick
  /// @param ball Ball object
  /// @param brick Brick object
  /// @return true if collision detected, false otherwise
  bool detect(const Ball& ball, const Brick& brick) const;

  /// @brief Detect collision between paddle and brick
  /// @param paddle Paddle object
  /// @param brick Brick object
  /// @return true if collision detected, false otherwise
  bool detect(const Paddle& paddle, const Brick& brick) const;
};

#endif  // INCLUDE_COLLISION_H_