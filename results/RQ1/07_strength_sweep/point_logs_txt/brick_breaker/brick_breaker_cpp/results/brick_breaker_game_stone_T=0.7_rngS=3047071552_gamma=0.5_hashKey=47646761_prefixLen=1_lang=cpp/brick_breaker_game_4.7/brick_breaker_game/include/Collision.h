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
 * @brief Handles collision detection and response between game entities.
 * 
 * This class provides methods to detect collisions between different game
 * objects like ball and paddle, ball and brick, etc.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object.
   */
  Collision();

  /**
   * @brief Detect collision between two game entities.
   * 
   * @param ball The ball entity.
   * @param paddle The paddle entity.
   * @return true if collision is detected.
   * @return false if no collision is detected.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between two game entities.
   * 
   * @param ball The ball entity.
   * @param brick The brick entity.
   * @return true if collision is detected.
   * @return false if no collision is detected.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  static constexpr int kCollisionThreshold = 10;  ///< Collision detection threshold.
};

#endif  // INCLUDE_COLLISION_H_