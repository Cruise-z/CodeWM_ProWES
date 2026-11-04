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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int paddle_x = paddle.getPositionX();
  int paddle_y = paddle.getPositionY();
  
  // Assuming ball and paddle have fixed sizes for collision detection
  // Ball radius is 5, paddle width is 40, height is 10
  const int kBallRadius = 5;
  const int kPaddleWidth = 40;
  const int kPaddleHeight = 10;
  
  // Check if ball's x coordinate is within paddle's x range
  bool x_collision = (ball_x + kBallRadius >= paddle_x) && 
                     (ball_x - kBallRadius <= paddle_x + kPaddleWidth);
  
  // Check if ball's y coordinate is within paddle's y range
  bool y_collision = (ball_y + kBallRadius >= paddle_y) && 
                     (ball_y - kBallRadius <= paddle_y + kPaddleHeight);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  
  // Assuming ball radius is 5 and brick size is 40x20
  const int kBallRadius = 5;
  const int kBrickWidth = 40;
  const int kBrickHeight = 20;
  
  // Check if ball's x coordinate is within brick's x range
  bool x_collision = (ball_x + kBallRadius >= brick_x) && 
                     (ball_x - kBallRadius <= brick_x + kBrickWidth);
  
  // Check if ball's y coordinate is within brick's y range
  bool y_collision = (ball_y + kBallRadius >= brick_y) && 
                     (ball_y - kBallRadius <= brick_y + kBrickHeight);
  
  return x_collision && y_collision;
}

bool Collision::detect(const Paddle& paddle, const Brick& brick) const {
  // This method is not used in current game logic but provided for completeness
  // Simple axis-aligned bounding box collision detection
  int paddle_x = paddle.getPositionX();
  int paddle_y = paddle.getPositionY();
  int brick_x = brick.getPositionX();
  int brick_y = brick.getPositionY();
  
  // Assuming paddle size is 40x10 and brick size is 40x20
  const int kPaddleWidth = 40;
  const int kPaddleHeight = 10;
  const int kBrickWidth = 40;
  const int kBrickHeight = 20;
  
  // Check if paddle's x coordinate is within brick's x range
  bool x_collision = (paddle_x + kPaddleWidth >= brick_x) && 
                     (paddle_x <= brick_x + kBrickWidth);
  
  // Check if paddle's y coordinate is within brick's y range
  bool y_collision = (paddle_y + kPaddleHeight >= brick_y) && 
                     (paddle_y <= brick_y + kBrickHeight);
  
  return x_collision && y_collision;
}