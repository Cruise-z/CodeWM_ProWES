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

// Forward declarations
class Ball;
class Brick;

/**
 * @brief Collision detection and response class
 * 
 * This class encapsulates the logic for detecting collisions between game entities
 * and determining appropriate responses.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object
   */
  Collision();

  /**
   * @brief Destroy the Collision object
   */
  ~Collision();

  /**
   * @brief Detect collision between ball and brick
   * 
   * This method determines whether the ball and brick are currently colliding.
   * Collision is detected based on bounding box intersection.
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return true If collision is detected
   * @return false If no collision is detected
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  // No private members needed for this simple collision detection
};

#endif  // INCLUDE_COLLISION_H_