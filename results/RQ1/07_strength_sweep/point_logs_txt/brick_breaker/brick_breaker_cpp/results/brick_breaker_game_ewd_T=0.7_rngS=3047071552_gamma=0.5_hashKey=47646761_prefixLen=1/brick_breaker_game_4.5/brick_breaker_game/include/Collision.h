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

#include <utility>

// Forward declarations
class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response between game objects.
 * This class provides methods to detect collisions between different game entities
 * and determine appropriate responses.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object.
   */
  Collision();

  /**
   * @brief Destroy the Collision object.
   */
  ~Collision();

  /**
   * @brief Detect collision between ball and paddle.
   * @param ball The ball object to check collision with.
   * @param paddle The paddle object to check collision with.
   * @return true if collision detected, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between ball and brick.
   * @param ball The ball object to check collision with.
   * @param brick The brick object to check collision with.
   * @return true if collision detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

  /**
   * @brief Detect collision between two bricks.
   * @param brick1 First brick object to check collision with.
   * @param brick2 Second brick object to check collision with.
   * @return true if collision detected, false otherwise.
   */
  bool detect(const Brick& brick1, const Brick& brick2) const;

 private:
  // Collision detection threshold
  static constexpr float kCollisionThreshold = 5.0f;
};

#endif  // INCLUDE_COLLISION_H_