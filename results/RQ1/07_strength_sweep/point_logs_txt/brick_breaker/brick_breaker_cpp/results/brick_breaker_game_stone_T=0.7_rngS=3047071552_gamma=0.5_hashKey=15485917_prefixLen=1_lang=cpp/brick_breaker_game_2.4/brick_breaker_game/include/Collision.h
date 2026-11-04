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

// Forward declarations to avoid including full headers and reduce compilation dependencies
class Ball;
class Paddle;
class Brick;

/**
 * @brief Handles collision detection and response logic.
 * 
 * This class provides methods to detect collisions between game objects
 * and determine appropriate responses based on the collision type.
 */
class Collision {
 public:
  /**
   * @brief Constructs a new Collision object.
   * 
   * Initializes the collision detection system with default parameters.
   */
  Collision();

  /**
   * @brief Detects collision between the ball and the paddle.
   * 
   * Determines if the ball has collided with the paddle based on their
   * current positions and dimensions.
   * 
   * @param ball The ball object to check for collision.
   * @param paddle The paddle object to check for collision.
   * @return true if collision occurs, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detects collision between the ball and a brick.
   * 
   * Determines if the ball has collided with a brick based on their
   * current positions and dimensions.
   * 
   * @param ball The ball object to check for collision.
   * @param brick The brick object to check for collision.
   * @return true if collision occurs, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  // Collision detection parameters
  static constexpr int kBallRadius = 5;      ///< Radius of the ball for collision detection
  static constexpr int kPaddleWidth = 60;    ///< Width of the paddle for collision detection
  static constexpr int kPaddleHeight = 10;   ///< Height of the paddle for collision detection
  static constexpr int kBrickWidth = 60;     ///< Width of the brick for collision detection
  static constexpr int kBrickHeight = 20;    ///< Height of the brick for collision detection
};

#endif  // INCLUDE_COLLISION_H_