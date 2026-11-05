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
#include "Brick.h"

/**
 * @brief Handles collision detection between game entities.
 * 
 * This class provides methods to detect collisions between the ball and bricks,
 * implementing the core collision logic for the Pong game.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object.
   */
  Collision();

  /**
   * @brief Detect collision between ball and brick.
   * 
   * Checks if the ball has collided with the given brick based on their
   * positions and sizes.
   * 
   * @param ball The ball entity to check collision for.
   * @param brick The brick entity to check collision with.
   * @return true if collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  // No private members needed for this simple collision detection
};

#endif  // INCLUDE_COLLISION_H_