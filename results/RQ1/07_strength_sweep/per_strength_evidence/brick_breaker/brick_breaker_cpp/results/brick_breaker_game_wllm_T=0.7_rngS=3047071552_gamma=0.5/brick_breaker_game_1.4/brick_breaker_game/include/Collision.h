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

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

/**
 * @brief Handles collision detection between game entities.
 * 
 * This class provides methods to detect collisions between different game objects
 * such as the ball and paddle, or the ball and bricks.
 */
class Collision {
 public:
  /**
   * @brief Constructs a new Collision object.
   */
  Collision();

  /**
   * @brief Detects collision between two game entities.
   * 
   * This method checks if the ball has collided with the given entity.
   * 
   * @param ball The ball entity to check collision for.
   * @param entity The entity to check collision against.
   * @return true if a collision occurred, false otherwise.
   */
  bool detect(const Ball& ball, const Paddle& entity) const;
  
  /**
   * @brief Detects collision between two game entities.
   * 
   * This method checks if the ball has collided with the given entity.
   * 
   * @param ball The ball entity to check collision for.
   * @param entity The entity to check collision against.
   * @return true if a collision occurred, false otherwise.
   */
  bool detect(const Ball& ball, const Brick& entity) const;

 private:
  /**
   * @brief Helper method to check if two rectangles overlap.
   * 
   * This method determines if two rectangles defined by their position and dimensions overlap.
   * 
   * @param x1 The x-coordinate of the first rectangle's top-left corner.
   * @param y1 The y-coordinate of the first rectangle's top-left corner.
   * @param width1 The width of the first rectangle.
   * @param height1 The height of the first rectangle.
   * @param x2 The x-coordinate of the second rectangle's top-left corner.
   * @param y2 The y-coordinate of the second rectangle's top-left corner.
   * @param width2 The width of the second rectangle.
   * @param height2 The height of the second rectangle.
   * @return true if the rectangles overlap, false otherwise.
   */
  bool checkRectangleOverlap(int x1, int y1, int width1, int height1,
                            int x2, int y2, int width2, int height2) const;
};

#endif  // INCLUDE_COLLISION_H_