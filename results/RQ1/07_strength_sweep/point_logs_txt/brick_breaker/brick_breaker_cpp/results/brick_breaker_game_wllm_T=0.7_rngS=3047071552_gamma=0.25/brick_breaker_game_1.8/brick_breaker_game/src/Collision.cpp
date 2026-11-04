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
  // Simple axis-aligned bounding box collision detection
  return (ball.getX() + 10 >= paddle.getX() && 
          ball.getX() <= paddle.getX() + paddle.getWidth() &&
          ball.getY() + 10 >= paddle.getY() && 
          ball.getY() <= paddle.getY() + paddle.getHeight());
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  return (ball.getX() + 10 >= brick.getX() && 
          ball.getX() <= brick.getX() + brick.getWidth() &&
          ball.getY() + 10 >= brick.getY() && 
          ball.getY() <= brick.getY() + brick.getHeight());
}

std::string Collision::handlePaddleCollision(Ball& ball, const Paddle& paddle) const {
  // Reverse the ball's vertical velocity when hitting the paddle
  ball.setVelocity(ball.getDX(), -ball.getDY());
  return "Paddle collision handled";
}

std::string Collision::handleBrickCollision(Ball& ball, Brick& brick) const {
  // Reverse the ball's vertical velocity when hitting a brick
  ball.setVelocity(ball.getDX(), -ball.getDY());
  // Destroy the brick
  brick.destroy();
  return "Brick collision handled";
}