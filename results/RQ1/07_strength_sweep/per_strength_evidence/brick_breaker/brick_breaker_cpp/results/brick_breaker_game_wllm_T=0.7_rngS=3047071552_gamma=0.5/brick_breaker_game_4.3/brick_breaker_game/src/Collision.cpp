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

bool Collision::detect(const Ball& ball, const Brick& brick) {
  // Get positions of ball and brick
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Assuming ball and brick have the same width and height for simplicity
  const float ball_size = 10.0f;   // Half-width/height of ball
  const float brick_size = 20.0f;  // Half-width/height of brick
  
  // Calculate boundaries
  float ball_left = ball_pos.first - ball_size;
  float ball_right = ball_pos.first + ball_size;
  float ball_top = ball_pos.second - ball_size;
  float ball_bottom = ball_pos.second + ball_size;
  
  float brick_left = brick_pos.first - brick_size;
  float brick_right = brick_pos.first + brick_size;
  float brick_top = brick_pos.second - brick_size;
  float brick_bottom = brick_pos.second + brick_size;
  
  // Check for intersection
  return ball_right > brick_left &&
         ball_left < brick_right &&
         ball_bottom > brick_top &&
         ball_top < brick_bottom;
}