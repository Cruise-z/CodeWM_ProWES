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
 * @brief Collision detection and response system
 * 
 * This class handles all collision detection logic between game entities
 * and provides appropriate responses for different collision scenarios.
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
   * This method determines whether the ball has collided with the paddle
   * based on their current positions and dimensions.
   * 
   * @param ball Reference to the ball object
   * @param paddle Reference to the paddle object
   * @return true if collision detected
   * @return false if no collision
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detect collision between ball and brick
   * 
   * This method determines whether the ball has collided with a brick
   * based on their current positions and dimensions.
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return true if collision detected
   * @return false if no collision
   */
  bool detect(const Ball& ball, const Brick& brick) const;

  /**
   * @brief Handle collision response
   * 
   * This method processes the response to a detected collision,
   * such as changing ball direction or destroying bricks.
   * 
   * @param ball Reference to the ball object
   * @param paddle Reference to the paddle object
   * @return std::string Status message indicating response result
   */
  std::string respond(Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Handle collision response for ball and brick
   * 
   * This method processes the response to a ball-brick collision,
   * such as destroying the brick and bouncing the ball.
   * 
   * @param ball Reference to the ball object
   * @param brick Reference to the brick object
   * @return std::string Status message indicating response result
   */
  std::string respond(Ball& ball, Brick& brick) const;

 private:
  // Helper methods for collision detection
  bool isColliding(int x1, int y1, int w1, int h1, int x2, int y2, int w2, int h2) const;
};

#endif  // INCLUDE_COLLISION_H_