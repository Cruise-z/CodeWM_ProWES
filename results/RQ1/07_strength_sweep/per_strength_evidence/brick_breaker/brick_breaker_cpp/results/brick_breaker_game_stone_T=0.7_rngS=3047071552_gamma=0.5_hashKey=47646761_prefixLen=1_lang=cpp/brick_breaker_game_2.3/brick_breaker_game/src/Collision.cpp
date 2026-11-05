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
#include <cmath>

Collision::Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Calculate distance between ball and paddle centers
  float dx = ball_pos.first - paddle_pos.first;
  float dy = ball_pos.second - paddle_pos.second;
  float distance = std::sqrt(dx * dx + dy * dy);
  
  // Check if distance is less than collision threshold
  return distance < kCollisionThreshold;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Calculate distance between ball and brick centers
  float dx = ball_pos.first - brick_pos.first;
  float dy = ball_pos.second - brick_pos.second;
  float distance = std::sqrt(dx * dx + dy * dy);
  
  // Check if distance is less than collision threshold
  return distance < kCollisionThreshold;
}