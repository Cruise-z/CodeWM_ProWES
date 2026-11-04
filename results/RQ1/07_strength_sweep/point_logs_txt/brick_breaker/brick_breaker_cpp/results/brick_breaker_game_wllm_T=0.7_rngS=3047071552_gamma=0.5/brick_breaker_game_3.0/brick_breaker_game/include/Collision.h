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
 * This class provides methods to detect collisions between different game objects
 * such as the ball and bricks, or the ball and paddle.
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
   * This method determines whether two entities (ball, paddle, brick) are colliding
   * based on their positions and dimensions.
   * 
   * @param ball The ball entity to check collision for.
   * @param entity The entity to check collision against (paddle or brick).
   * @return bool True if collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& entity) const;
  
  /**
   * @brief Detects collision between two game entities.
   * 
   * This method determines whether two entities (ball, paddle, brick) are colliding
   * based on their positions and dimensions.
   * 
   * @param ball The ball entity to check collision for.
   * @param entity The entity to check collision against (paddle or brick).
   * @return bool True if collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& entity) const;

 private:
  // No private members needed for current implementation
};

#endif  // INCLUDE_COLLISION_H_