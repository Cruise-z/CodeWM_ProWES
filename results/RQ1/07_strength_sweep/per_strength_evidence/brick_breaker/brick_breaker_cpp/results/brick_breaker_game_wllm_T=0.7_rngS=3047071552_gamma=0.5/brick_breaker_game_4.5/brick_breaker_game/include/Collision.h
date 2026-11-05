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

class Ball;
class Paddle;
class Brick;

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
   * @brief Detects collision between the ball and the paddle.
   * 
   * @param ball The game ball
   * @param paddle The player paddle
   * @return bool True if collision occurs, false otherwise
   */
  bool detectBallPaddleCollision(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detects collision between the ball and a brick.
   * 
   * @param ball The game ball
   * @param brick The brick to check collision against
   * @return bool True if collision occurs, false otherwise
   */
  bool detectBallBrickCollision(const Ball& ball, const Brick& brick) const;

  /**
   * @brief Detects collision between the ball and the game boundaries.
   * 
   * @param ball The game ball
   * @return bool True if collision with boundaries occurs, false otherwise
   */
  bool detectBoundaryCollision(const Ball& ball) const;

 private:
  /** @brief Minimum distance threshold for collision detection */
  static constexpr float kCollisionThreshold = 0.1f;
};

#endif  // INCLUDE_COLLISION_H_