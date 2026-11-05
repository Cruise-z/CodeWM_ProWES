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

// Forward declarations to avoid including full headers and reduce compilation dependencies
class Ball;
class Paddle;
class Brick;

/**
 * @brief Collision class handles collision detection and response logic.
 * 
 * This class provides methods to detect collisions between game entities
 * such as the ball and paddle, or the ball and bricks. It encapsulates
 * the core collision rules for the Pong game.
 */
class Collision {
 public:
  /**
   * @brief Constructs a new Collision instance.
   * 
   * Initializes the collision detector with default settings.
   */
  Collision();

  /**
   * @brief Detects collision between ball and paddle.
   * 
   * Determines whether the ball has collided with the paddle based on their
   * current positions and dimensions.
   * 
   * @param ball The ball entity to check collision for.
   * @param paddle The paddle entity to check collision with.
   * @return bool True if collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& paddle) const;

  /**
   * @brief Detects collision between ball and brick.
   * 
   * Determines whether the ball has collided with a brick based on their
   * current positions and dimensions.
   * 
   * @param ball The ball entity to check collision for.
   * @param brick The brick entity to check collision with.
   * @return bool True if collision is detected, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& brick) const;

  /**
   * @brief Detects collision between two entities.
   * 
   * Generic collision detection method that checks if two rectangular
   * entities overlap.
   * 
   * @param x1 X coordinate of first entity.
   * @param y1 Y coordinate of first entity.
   * @param width1 Width of first entity.
   * @param height1 Height of first entity.
   * @param x2 X coordinate of second entity.
   * @param y2 Y coordinate of second entity.
   * @param width2 Width of second entity.
   * @param height2 Height of second entity.
   * @return bool True if entities collide, false otherwise.
   */
  bool detect(int x1, int y1, int width1, int height1,
              int x2, int y2, int width2, int height2) const;
};

#endif  // INCLUDE_COLLISION_H_