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

Collision::Collision() = default;

Collision::~Collision() = default;

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  auto ball_pos = ball.getPosition();
  auto paddle_pos = paddle.getPosition();
  
  // Calculate distances between ball and paddle
  float dx = ball_pos.first - paddle_pos.first;
  float dy = ball_pos.second - paddle_pos.second;
  
  // Check if ball is within paddle bounds
  if (dx >= -paddle.kWidth/2 && dx <= paddle.kWidth/2) {
    if (dy >= -paddle.kHeight/2 && dy <= paddle.kHeight/2) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Calculate distances between ball and brick
  float dx = ball_pos.first - brick_pos.first;
  float dy = ball_pos.second - brick_pos.second;
  
  // Check if ball is within brick bounds
  if (dx >= -brick.kWidth/2 && dx <= brick.kWidth/2) {
    if (dy >= -brick.kHeight/2 && dy <= brick.kHeight/2) {
      return true;
    }
  }
  
  return false;
}