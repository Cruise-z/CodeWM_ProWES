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
  // Get ball and paddle positions
  int ball_x = ball.getX();
  int ball_y = ball.getY();
  int paddle_x = paddle.getX();
  int paddle_y = paddle.getY();
  
  // Calculate distance between ball and paddle
  int dx = ball_x - paddle_x;
  int dy = ball_y - paddle_y;
  
  // Calculate squared distance to avoid sqrt computation
  int distance_squared = dx * dx + dy * dy;
  
  // Compare with squared collision threshold
  int threshold_squared = kCollisionThreshold * kCollisionThreshold;
  
  // Return true if distance is less than or equal to threshold
  return distance_squared <= threshold_squared;
}