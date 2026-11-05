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

Collision::Collision() {}

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontal_collision = (ball_pos.first >= paddle_pos.first && 
                               ball_pos.first <= paddle_pos.first + kPaddleWidth);
  
  // Check if ball is within paddle's vertical bounds
  bool vertical_collision = (ball_pos.second >= paddle_pos.second && 
                             ball_pos.second <= paddle_pos.second + kPaddleHeight);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Check if ball is within brick's horizontal bounds
  bool horizontal_collision = (ball_pos.first >= brick_pos.first && 
                               ball_pos.first <= brick_pos.first + kBrickWidth);
  
  // Check if ball is within brick's vertical bounds
  bool vertical_collision = (ball_pos.second >= brick_pos.second && 
                             ball_pos.second <= brick_pos.second + kBrickHeight);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}