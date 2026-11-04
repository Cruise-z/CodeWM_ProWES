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
  // Get ball properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_radius = 5;  // Assuming ball radius is 5 for collision detection

  // Get paddle properties
  int paddle_x = entity.getX();
  int paddle_y = entity.getY();
  int paddle_width = entity.getWidth();
  int paddle_height = entity.getHeight();

  // Simple AABB (Axis-Aligned Bounding Box) collision detection
  // Check if ball's center is within paddle boundaries
  if (ball_x + ball_radius >= paddle_x && 
      ball_x - ball_radius <= paddle_x + paddle_width &&
      ball_y + ball_radius >= paddle_y && 
      ball_y - ball_radius <= paddle_y + paddle_height) {
    return true;
  }

  return false;
}

bool Collision::detect(const Ball& ball, const Brick& entity) const {
  // Get ball properties
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int ball_radius = 5;  // Assuming ball radius is 5 for collision detection

  // Get brick properties
  int brick_x = entity.getX();
  int brick_y = entity.getY();
  int brick_width = entity.getWidth();
  int brick_height = entity.getHeight();

  // Simple AABB (Axis-Aligned Bounding Box) collision detection
  // Check if ball's center is within brick boundaries
  if (ball_x + ball_radius >= brick_x && 
      ball_x - ball_radius <= brick_x + brick_width &&
      ball_y + ball_radius >= brick_y && 
      ball_y - ball_radius <= brick_y + brick_height) {
    return true;
  }

  return false;
}