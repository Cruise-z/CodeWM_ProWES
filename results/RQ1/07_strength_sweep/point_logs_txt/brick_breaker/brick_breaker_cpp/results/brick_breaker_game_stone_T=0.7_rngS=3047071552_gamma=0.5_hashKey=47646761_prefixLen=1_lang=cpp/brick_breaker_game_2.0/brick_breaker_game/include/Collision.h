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

/// @brief Collision detection system
class Collision {
 public:
  /// @brief Default constructor
  Collision();

  /// @brief Detect collision between two entities
  /// @param ball Ball entity
  /// @param paddle Paddle entity
  /// @return True if collision is detected, false otherwise
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /// @brief Detect collision between two entities
  /// @param ball Ball entity
  /// @param brick Brick entity
  /// @return True if collision is detected, false otherwise
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  /// @brief Check if two rectangles overlap
  /// @param x1 X position of first rectangle
  /// @param y1 Y position of first rectangle
  /// @param width1 Width of first rectangle
  /// @param height1 Height of first rectangle
  /// @param x2 X position of second rectangle
  /// @param y2 Y position of second rectangle
  /// @param width2 Width of second rectangle
  /// @param height2 Height of second rectangle
  /// @return True if rectangles overlap, false otherwise
  bool checkRectangleOverlap(float x1, float y1, float width1, float height1,
                             float x2, float y2, float width2, float height2) const;
};

#endif  // INCLUDE_COLLISION_H_