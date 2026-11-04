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
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response in the Pong game
 * 
 * This class encapsulates all collision detection logic between game entities.
 * It provides methods to detect when objects intersect and determine appropriate
 * responses for different types of collisions.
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
   * @brief Detect collision between ball and paddle
   * 
   * Checks if the ball has collided with the paddle based on their positions
   * and dimensions. This is a simple axis-aligned bounding box collision check.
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
   * Checks if the ball has collided with a brick based on their positions
   * and dimensions. This is a simple axis-aligned bounding box collision check.
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return true if collision detected
   * @return false if no collision detected
   */
  bool detect(const Ball& ball, const Brick& brick) const;

  /**
   * @brief Detect collision between ball and walls
   * 
   * Checks if the ball has hit any of the game boundaries (top, bottom, left, right).
   * This determines if the ball should bounce off the walls.
   * 
   * @param ball Reference to the ball object
   * @param width Width of the game area
   * @param height Height of the game area
   * @return true if collision with wall detected
   * @return false if no collision with walls
   */
  bool detectWallCollision(const Ball& ball, int width, int height) const;

 private:
  // No private members needed for current implementation
};

#endif  // INCLUDE_COLLISION_H_