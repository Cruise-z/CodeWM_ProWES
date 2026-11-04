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
   * @brief Detect collision between two game objects.
   * 
   * @param ball The ball object.
   * @param paddle The paddle object.
   * @return true if collision is detected between ball and paddle.
   * @return false if no collision is detected between ball and paddle.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between two game objects.
   * 
   * @param ball The ball object.
   * @param brick The brick object.
   * @return true if collision is detected between ball and brick.
   * @return false if no collision is detected between ball and brick.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  static constexpr float kCollisionThreshold = 10.0f;  ///< Threshold for collision detection.
};

#endif  // INCLUDE_COLLISION_H_