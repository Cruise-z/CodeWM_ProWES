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
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball is within paddle's vertical bounds
  if (ball_pos.second + kCollisionThreshold >= paddle_pos.second &&
      ball_pos.second - kCollisionThreshold <= paddle_pos.second + paddle.height_) {
    
    // Check if ball is within paddle's horizontal bounds
    if (ball_pos.first + kCollisionThreshold >= paddle_pos.first &&
        ball_pos.first - kCollisionThreshold <= paddle_pos.first + paddle.width_) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  auto ball_pos = ball.getPosition();
  auto brick_pos = brick.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Check if ball is within brick's vertical bounds
  if (ball_pos.second + kCollisionThreshold >= brick_pos.second &&
      ball_pos.second - kCollisionThreshold <= brick_pos.second + brick.height_) {
    
    // Check if ball is within brick's horizontal bounds
    if (ball_pos.first + kCollisionThreshold >= brick_pos.first &&
        ball_pos.first - kCollisionThreshold <= brick_pos.first + brick.width_) {
      return true;
    }
  }
  
  return false;
}

bool Collision::detect(const Brick& brick1, const Brick& brick2) const {
  auto pos1 = brick1.getPosition();
  auto pos2 = brick2.getPosition();
  
  // Simple axis-aligned bounding box collision detection
  // Check if bricks are colliding vertically
  if (pos1.second + brick1.height_ >= pos2.second &&
      pos1.second <= pos2.second + brick2.height_) {
    
    // Check if bricks are colliding horizontally
    if (pos1.first + brick1.width_ >= pos2.first &&
        pos1.first <= pos2.first + brick2.width_) {
      return true;
    }
  }
  
  return false;
}