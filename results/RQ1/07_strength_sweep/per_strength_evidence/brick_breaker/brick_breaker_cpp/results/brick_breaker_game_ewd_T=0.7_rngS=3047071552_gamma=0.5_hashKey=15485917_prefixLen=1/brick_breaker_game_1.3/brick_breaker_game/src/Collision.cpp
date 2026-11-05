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
  
  // Simple collision detection: check if ball is within paddle bounds
  // Assuming paddle is horizontal and ball is a point
  int ball_x = ball_pos.first;
  int ball_y = ball_pos.second;
  int paddle_x = paddle_pos.first;
  int paddle_y = paddle_pos.second;
  
  // Check if ball is near paddle vertically and horizontally
  if (ball_y >= paddle_y && ball_y <= paddle_y + 10) {  // Paddle height assumed to be 10
    if (ball_x >= paddle_x && ball_x <= paddle_x + 100) {  // Paddle width assumed to be 100
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple collision detection: check if ball is within brick bounds
  int ball_x = ball_pos.first;
  int ball_y = ball_pos.second;
  int brick_x = brick_pos.first;
  int brick_y = brick_pos.second;
  
  // Check if ball is within brick boundaries
  if (ball_x >= brick_x && ball_x <= brick_x + 50) {  // Brick width assumed to be 50
    if (ball_y >= brick_y && ball_y <= brick_y + 20) {  // Brick height assumed to be 20
      return true;
    }
  }
  
  return false;
}