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
 * @brief Handles collision detection and response for game entities
 * 
 * This class provides methods to detect collisions between different game objects
 * such as the ball and paddle, ball and brick, etc. It implements the core
 * collision rules of the Pong game.
 */
class Collision {
 public:
  /**
   * @brief Construct a new Collision object
   * 
   * Default constructor for the Collision class
   */
  Collision() = default;

  /**
   * @brief Destroy the Collision object
   * 
   * Default destructor
   */
  ~Collision() = default;

  /**
   * @brief Detect collision between ball and paddle
   * 
   * Checks if the ball and paddle are colliding based on their positions and dimensions
   * 
   * @param ball Reference to the ball object
   * @param paddle Reference to the paddle object
   * @return true if collision detected
   * @return false if no collision detected
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between ball and brick
   * 
   * Checks if the ball and brick are colliding based on their positions and dimensions
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return true if collision detected
   * @return false if no collision detected
   */
  bool detect(const Ball& ball, const Brick& brick) const;
};

#endif  // INCLUDE_COLLISION_H_