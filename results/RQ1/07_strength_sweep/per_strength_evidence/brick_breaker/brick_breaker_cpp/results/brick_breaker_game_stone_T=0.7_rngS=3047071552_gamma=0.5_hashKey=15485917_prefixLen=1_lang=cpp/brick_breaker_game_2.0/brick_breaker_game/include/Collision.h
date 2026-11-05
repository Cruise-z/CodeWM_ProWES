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
 * @brief Static class for handling collision detection and response logic.
 */
class Collision {
 public:
  /**
   * @brief Detect collision between ball and paddle.
   * 
   * @param ball The ball entity.
   * @param paddle The paddle entity.
   * @return true If collision is detected.
   * @return false If no collision is detected.
   */
  static bool detect(const Ball& ball, const Paddle& paddle);

  /**
   * @brief Detect collision between ball and brick.
   * 
   * @param ball The ball entity.
   * @param brick The brick entity.
   * @return true If collision is detected.
   * @return false If no collision is detected.
   */
  static bool detect(const Ball& ball, const Brick& brick);
};

#endif  // INCLUDE_COLLISION_H_