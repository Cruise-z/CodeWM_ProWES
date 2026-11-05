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

#include "Collision.h"

Collision::Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& entity) const {
  // Get ball position and dimensions
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int ball_radius = 5;  // Assuming ball radius is 5 for collision detection
  
  // Get paddle position and dimensions
  int paddle_x = entity.getPositionX();
  int paddle_y = entity.getPositionY();
  int paddle_width = Paddle::kWidth;
  int paddle_height = Paddle::kHeight;
  
  // Check if ball and paddle rectangles overlap
  return checkRectangleOverlap(
      ball_x - ball_radius, ball_y - ball_radius, 
      ball_radius * 2, ball_radius * 2,
      paddle_x, paddle_y, 
      paddle_width, paddle_height);
}

bool Collision::detect(const Ball& ball, const Brick& entity) const {
  // Get ball position and dimensions
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int ball_radius = 5;  // Assuming ball radius is 5 for collision detection
  
  // Get brick position and dimensions
  int brick_x = entity.getPositionX();
  int brick_y = entity.getPositionY();
  int brick_width = Brick::kWidth;
  int brick_height = Brick::kHeight;
  
  // Check if ball and brick rectangles overlap
  return checkRectangleOverlap(
      ball_x - ball_radius, ball_y - ball_radius, 
      ball_radius * 2, ball_radius * 2,
      brick_x, brick_y, 
      brick_width, brick_height);
}

bool Collision::checkRectangleOverlap(int x1, int y1, int width1, int height1,
                                      int x2, int y2, int width2, int height2) const {
  // Check if rectangles overlap
  return (x1 < x2 + width2) && (x1 + width1 > x2) &&
         (y1 < y2 + height2) && (y1 + height1 > y2);
}