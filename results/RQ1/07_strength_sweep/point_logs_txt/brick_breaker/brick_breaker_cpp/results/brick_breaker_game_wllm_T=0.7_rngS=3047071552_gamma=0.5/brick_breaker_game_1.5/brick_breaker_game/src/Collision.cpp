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

bool Collision::detect(const Ball& ball, const Paddle& entity) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  int ball_dx = ball.getVelocityX();
  int ball_dy = ball.getVelocityY();
  
  int paddle_x = entity.getPositionX();
  int paddle_y = entity.getPositionY();
  int paddle_width = entity.getWidth();
  int paddle_height = entity.getHeight();
  
  // Check if ball is within paddle's vertical bounds
  if (ball_y + 5 >= paddle_y && ball_y <= paddle_y + paddle_height) {
    // Check if ball is within paddle's horizontal bounds
    if (ball_x + 5 >= paddle_x && ball_x <= paddle_x + paddle_width) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& entity) const {
  int ball_x = ball.getPositionX();
  int ball_y = ball.getPositionY();
  
  int brick_x = entity.getPositionX();
  int brick_y = entity.getPositionY();
  int brick_width = entity.getWidth();
  int brick_height = entity.getHeight();
  
  // Check if ball is within brick's vertical bounds
  if (ball_y + 5 >= brick_y && ball_y <= brick_y + brick_height) {
    // Check if ball is within brick's horizontal bounds
    if (ball_x + 5 >= brick_x && ball_x <= brick_x + brick_width) {
      return true;
    }
  }
  
  return false;
}