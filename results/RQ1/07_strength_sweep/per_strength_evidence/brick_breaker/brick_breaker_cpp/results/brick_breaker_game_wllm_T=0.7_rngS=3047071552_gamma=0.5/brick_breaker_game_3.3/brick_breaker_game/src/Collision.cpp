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

/// @brief Constructs a new Collision instance
Collision::Collision() {}

/// @brief Detects collision between ball and paddle
/// @param ball The ball instance
/// @param paddle The paddle instance
/// @return True if collision is detected, false otherwise
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Simple collision detection: check if ball is within paddle bounds
  // Assuming paddle is rectangle centered at paddle_pos with width 100 and height 10
  int paddle_left = paddle_pos.first - 50;
  int paddle_right = paddle_pos.first + 50;
  int paddle_top = paddle_pos.second;
  int paddle_bottom = paddle_pos.second + 10;
  
  int ball_x = ball_pos.first;
  int ball_y = ball_pos.second;
  
  return (ball_x >= paddle_left && ball_x <= paddle_right &&
          ball_y >= paddle_top && ball_y <= paddle_bottom);
}

/// @brief Detects collision between ball and brick
/// @param ball The ball instance
/// @param brick The brick instance
/// @return True if collision is detected, false otherwise
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  if (!brick.isAlive()) {
    return false;
  }
  
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple collision detection: check if ball is within brick bounds
  // Assuming brick is rectangle centered at brick_pos with width 50 and height 20
  int brick_left = brick_pos.first - 25;
  int brick_right = brick_pos.first + 25;
  int brick_top = brick_pos.second;
  int brick_bottom = brick_pos.second + 20;
  
  int ball_x = ball_pos.first;
  int ball_y = ball_pos.second;
  
  return (ball_x >= brick_left && ball_x <= brick_right &&
          ball_y >= brick_top && ball_y <= brick_bottom);
}