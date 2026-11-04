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

#include <string>
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Collision detection and response handler
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object
   */
  Collision();

  /**
   * @brief Detect collision between ball and paddle
   * @param ball Ball entity
   * @param paddle Paddle entity
   * @return true if collision occurred, false otherwise
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between ball and brick
   * @param ball Ball entity
   * @param brick Brick entity
   * @return true if collision occurred, false otherwise
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  /**
   * @brief Check if two rectangles intersect
   * @param x1 X coordinate of first rectangle
   * @param y1 Y coordinate of first rectangle
   * @param w1 Width of first rectangle
   * @param h1 Height of first rectangle
   * @param x2 X coordinate of second rectangle
   * @param y2 Y coordinate of second rectangle
   * @param w2 Width of second rectangle
   * @param h2 Height of second rectangle
   * @return true if rectangles intersect, false otherwise
   */
  bool rectanglesIntersect(int x1, int y1, int w1, int h1, 
                          int x2, int y2, int w2, int h2) const;
};

#endif  // INCLUDE_COLLISION_H_