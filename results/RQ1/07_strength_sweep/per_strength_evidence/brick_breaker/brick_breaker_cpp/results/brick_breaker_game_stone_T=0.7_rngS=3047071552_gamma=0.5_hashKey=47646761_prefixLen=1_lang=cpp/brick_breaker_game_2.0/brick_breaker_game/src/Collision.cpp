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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Get ball properties
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float ball_radius = 10.0f;  // Assuming ball radius is 10 for collision detection
  
  // Get paddle properties
  float paddle_x = paddle.getPositionX();
  float paddle_y = paddle.getPositionY();
  float paddle_width = Paddle::kWidth_;
  float paddle_height = Paddle::kHeight_;
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontal_collision = (ball_x >= paddle_x && ball_x <= paddle_x + paddle_width);
  
  // Check if ball is within paddle's vertical bounds
  bool vertical_collision = (ball_y >= paddle_y && ball_y <= paddle_y + paddle_height);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball properties
  float ball_x = ball.getPositionX();
  float ball_y = ball.getPositionY();
  float ball_radius = 10.0f;  // Assuming ball radius is 10 for collision detection
  
  // Get brick properties
  float brick_x = brick.getPositionX();
  float brick_y = brick.getPositionY();
  float brick_width = Brick::kWidth_;
  float brick_height = Brick::kHeight_;
  
  // Check if ball is within brick's horizontal bounds
  bool horizontal_collision = (ball_x >= brick_x && ball_x <= brick_x + brick_width);
  
  // Check if ball is within brick's vertical bounds
  bool vertical_collision = (ball_y >= brick_y && ball_y <= brick_y + brick_height);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}

bool Collision::checkRectangleOverlap(float x1, float y1, float width1, float height1,
                                      float x2, float y2, float width2, float height2) const {
  // Check if rectangles overlap
  return (x1 < x2 + width2 && x1 + width1 > x2 &&
          y1 < y2 + height2 && y1 + height1 > y2);
}