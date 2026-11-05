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

// Forward declarations to avoid including heavy headers
class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic for the Pong game.
 *        Implements rules for detecting collisions between game entities.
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
   * @brief Detect collision between ball and paddle.
   * 
   * @param ball Reference to the ball object
   * @param paddle Reference to the paddle object
   * @return true if collision detected
   * @return false if no collision detected
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between ball and brick.
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return true if collision detected
   * @return false if no collision detected
   */
  bool detect(const Ball& ball, const Brick& brick) const;

  /**
   * @brief Handle collision response between ball and paddle.
   * 
   * @param ball Reference to the ball object
   * @param paddle Reference to the paddle object
   * @return std::string Status message
   */
  std::string handlePaddleCollision(Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Handle collision response between ball and brick.
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return std::string Status message
   */
  std::string handleBrickCollision(Ball& ball, Brick& brick) const;
};

#endif  // INCLUDE_COLLISION_H_