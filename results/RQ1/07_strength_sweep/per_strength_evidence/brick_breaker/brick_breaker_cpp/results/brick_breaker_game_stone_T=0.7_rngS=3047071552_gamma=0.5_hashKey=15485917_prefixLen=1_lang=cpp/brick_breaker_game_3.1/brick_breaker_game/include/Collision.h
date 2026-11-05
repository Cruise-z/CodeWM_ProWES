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

/**
 * @brief Handles collision detection and response logic for the Pong game.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object.
   */
  Collision();

  /**
   * @brief Detect collision between ball and paddle.
   * @param ball The ball object
   * @param paddle The paddle object
   * @return true if collision occurs, false otherwise
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between ball and brick.
   * @param ball The ball object
   * @param brick The brick object
   * @return true if collision occurs, false otherwise
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  /**
   * @brief Helper method to check if two rectangles overlap.
   * @param pos1 Position of first rectangle (x, y)
   * @param width1 Width of first rectangle
   * @param height1 Height of first rectangle
   * @param pos2 Position of second rectangle (x, y)
   * @param width2 Width of second rectangle
   * @param height2 Height of second rectangle
   * @return true if rectangles overlap, false otherwise
   */
  bool rectanglesOverlap(
      const std::pair<int, int>& pos1, int width1, int height1,
      const std::pair<int, int>& pos2, int width2, int height2) const;
};

#endif  // INCLUDE_COLLISION_H_