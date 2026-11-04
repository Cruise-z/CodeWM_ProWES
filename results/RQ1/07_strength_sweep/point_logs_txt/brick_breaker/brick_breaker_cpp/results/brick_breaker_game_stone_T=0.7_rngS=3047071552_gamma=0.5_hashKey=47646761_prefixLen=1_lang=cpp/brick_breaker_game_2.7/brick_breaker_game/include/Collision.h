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
 * @brief Handles collision detection between game entities.
 * 
 * This class provides methods to detect collisions between the ball and other game objects.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object.
   */
  Collision();

  /**
   * @brief Detect collision between the ball and another entity.
   * 
   * @param ball The ball to check for collision.
   * @param paddle The paddle to check for collision.
   * @return true if collision occurs between ball and paddle.
   * @return false if no collision occurs.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between the ball and a brick.
   * 
   * @param ball The ball to check for collision.
   * @param brick The brick to check for collision.
   * @return true if collision occurs between ball and brick.
   * @return false if no collision occurs.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  static constexpr float kCollisionThreshold = 10.0f;  ///< Threshold for collision detection.
};

#endif  // INCLUDE_COLLISION_H_