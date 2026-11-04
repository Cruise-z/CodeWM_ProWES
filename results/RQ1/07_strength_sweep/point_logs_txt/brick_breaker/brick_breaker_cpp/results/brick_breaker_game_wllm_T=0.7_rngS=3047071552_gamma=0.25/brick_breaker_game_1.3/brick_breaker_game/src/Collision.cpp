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
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Calculate ball's bounding box
  int ball_left = ball_pos.first - kBallRadius;
  int ball_right = ball_pos.first + kBallRadius;
  int ball_top = ball_pos.second - kBallRadius;
  int ball_bottom = ball_pos.second + kBallRadius;
  
  // Calculate paddle's bounding box
  int paddle_left = paddle_pos.first - kPaddleWidth / 2;
  int paddle_right = paddle_pos.first + kPaddleWidth / 2;
  int paddle_top = paddle_pos.second - kPaddleHeight / 2;
  int paddle_bottom = paddle_pos.second + kPaddleHeight / 2;
  
  // Check for intersection
  return ball_right > paddle_left && 
         ball_left < paddle_right && 
         ball_bottom > paddle_top && 
         ball_top < paddle_bottom;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Calculate ball's bounding box
  int ball_left = ball_pos.first - kBallRadius;
  int ball_right = ball_pos.first + kBallRadius;
  int ball_top = ball_pos.second - kBallRadius;
  int ball_bottom = ball_pos.second + kBallRadius;
  
  // Calculate brick's bounding box
  int brick_left = brick_pos.first - kBrickWidth / 2;
  int brick_right = brick_pos.first + kBrickWidth / 2;
  int brick_top = brick_pos.second - kBrickHeight / 2;
  int brick_bottom = brick_pos.second + kBrickHeight / 2;
  
  // Check for intersection
  return ball_right > brick_left && 
         ball_left < brick_right && 
         ball_bottom > brick_top && 
         ball_top < brick_bottom;
}