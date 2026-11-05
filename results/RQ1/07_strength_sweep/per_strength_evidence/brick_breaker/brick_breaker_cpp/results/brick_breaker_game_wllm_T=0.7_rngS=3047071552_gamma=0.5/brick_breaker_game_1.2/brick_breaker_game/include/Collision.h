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
/// @brief Header file for the Collision class that handles collision detection in the Pong game.

#ifndef INCLUDE_COLLISION_H_
#define INCLUDE_COLLISION_H_

#include <string>
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/// @brief The Collision class handles collision detection between game objects.
class Collision {
 public:
  /// @brief Constructs a new Collision object.
  Collision();

  /// @brief Detects collision between the ball and the paddle.
  /// @param ball The ball object.
  /// @param paddle The paddle object.
  /// @return True if collision occurs, false otherwise.
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /// @brief Detects collision between the ball and a brick.
  /// @param ball The ball object.
  /// @param brick The brick object.
  /// @return True if collision occurs, false otherwise.
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  /// @brief Helper method to check if two rectangles intersect.
  /// @param x1, y1, w1, h1 First rectangle parameters.
  /// @param x2, y2, w2, h2 Second rectangle parameters.
  /// @return True if rectangles intersect, false otherwise.
  bool rectanglesIntersect(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) const;
};

#endif  // INCLUDE_COLLISION_H_