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
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  return rectanglesOverlap(
      ball_pos, 10, 10,  // Ball is 10x10
      paddle_pos, 
      paddle.kWidth_, 
      paddle.kHeight_);
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  return rectanglesOverlap(
      ball_pos, 10, 10,  // Ball is 10x10
      brick_pos, 
      brick.kWidth_, 
      brick.kHeight_);
}

bool Collision::rectanglesOverlap(
    const std::pair<int, int>& pos1, int width1, int height1,
    const std::pair<int, int>& pos2, int width2, int height2) const {
  // Check if rectangles overlap
  return (pos1.first < pos2.first + width2 &&
          pos1.first + width1 > pos2.first &&
          pos1.second < pos2.second + height2 &&
          pos1.second + height1 > pos2.second);
}