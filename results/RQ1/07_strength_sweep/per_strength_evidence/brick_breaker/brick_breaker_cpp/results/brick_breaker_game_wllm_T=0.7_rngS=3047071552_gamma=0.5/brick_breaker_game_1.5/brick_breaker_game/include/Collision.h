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
   * @brief Detects if two game entities are colliding.
   * 
   * This method checks for collision between a ball and another entity
   * (paddle or brick) based on their positions and dimensions.
   * 
   * @param ball The ball entity to check collision for.
   * @param entity The entity (paddle or brick) to check collision against.
   * @return true if collision detected, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& entity) const;
  
  /**
   * @brief Detects if two game entities are colliding.
   * 
   * This method checks for collision between a ball and another entity
   * (paddle or brick) based on their positions and dimensions.
   * 
   * @param ball The ball entity to check collision for.
   * @param entity The entity (paddle or brick) to check collision against.
   * @return true if collision detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& entity) const;
};

#endif  // INCLUDE_COLLISION_H_