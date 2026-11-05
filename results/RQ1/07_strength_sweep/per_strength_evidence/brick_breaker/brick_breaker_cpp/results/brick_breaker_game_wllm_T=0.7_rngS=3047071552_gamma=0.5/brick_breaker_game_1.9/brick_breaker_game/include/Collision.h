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
 * @brief Handles collision detection and response logic.
 * 
 * This class provides methods to detect collisions between game entities
 * and determine appropriate responses.
 */
class Collision {
 public:
  /**
   * @brief Constructs a new Collision object.
   */
  Collision();

  /**
   * @brief Detects collision between two game entities.
   * 
   * @param ball The ball entity to check collision with.
   * @param entity The entity to check collision with.
   * @return true if a collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& entity) const;

  /**
   * @brief Detects collision between ball and paddle.
   * 
   * @param ball The ball entity to check collision with.
   * @param paddle The paddle entity to check collision with.
   * @return true if a collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detects collision between ball and brick.
   * 
   * @param ball The ball entity to check collision with.
   * @param brick The brick entity to check collision with.
   * @return true if a collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  // No private members needed for current implementation
};

#endif  // INCLUDE_COLLISION_H_