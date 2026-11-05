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
#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

// Constructor implementation
Collision::Collision() {}

// Destructor implementation
Collision::~Collision() {}

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Get ball position and size
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  
  // Get paddle position and dimensions
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Check if ball is within paddle's horizontal bounds
  bool horizontal_collision = (ball_x >= paddle_x && 
                               ball_x <= paddle_x + kPaddleWidth);
  
  // Check if ball is within paddle's vertical bounds
  bool vertical_collision = (ball_y >= paddle_y && 
                             ball_y <= paddle_y + kPaddleHeight);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Get ball position and size
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  
  // Get brick position and dimensions
  // Note: For simplicity, we assume brick is at position (0, 0) in this basic implementation
  // In a real game, bricks would have specific positions
  int brick_x = 0;  // This would typically come from brick's position
  int brick_y = 0;  // This would typically come from brick's position
  
  // Check if ball is within brick's horizontal bounds
  bool horizontal_collision = (ball_x >= brick_x && 
                               ball_x <= brick_x + kBrickWidth);
  
  // Check if ball is within brick's vertical bounds
  bool vertical_collision = (ball_y >= brick_y && 
                             ball_y <= brick_y + kBrickHeight);
  
  // Return true if both horizontal and vertical collisions occur
  return horizontal_collision && vertical_collision;
}