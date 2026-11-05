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

bool Collision::detect(const Ball& ball, const Paddle& paddle) {
  // Simple axis-aligned bounding box collision detection
  // Assuming paddle is a rectangle and ball is a point or small circle
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Define collision thresholds (adjustable parameters)
  const int kPaddleWidth = 60;
  const int kPaddleHeight = 10;
  const int kBallRadius = 5;
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontal_collision = (ball_x >= paddle_x && 
                               ball_x <= paddle_x + kPaddleWidth);
  
  // Check if ball is within paddle's vertical bounds
  bool vertical_collision = (ball_y >= paddle_y && 
                             ball_y <= paddle_y + kPaddleHeight);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}

bool Collision::detect(const Ball& ball, const Brick& brick) {
  // Simple axis-aligned bounding box collision detection
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int brick_x = brick.getX();
  int brick_y = brick.getY();
  
  // Define collision thresholds (adjustable parameters)
  const int kBrickWidth = 50;
  const int kBrickHeight = 20;
  const int kBallRadius = 5;
  
  // Check if ball is within brick's horizontal bounds
  bool horizontal_collision = (ball_x >= brick_x && 
                               ball_x <= brick_x + kBrickWidth);
  
  // Check if ball is within brick's vertical bounds
  bool vertical_collision = (ball_y >= brick_y && 
                             ball_y <= brick_y + kBrickHeight);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}