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

// Constructor
Collision::Collision() = default;

// Destructor
Collision::~Collision() = default;

// Detect collision between ball and paddle
bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  // Simple axis-aligned bounding box collision detection
  return (ball.getX() < paddle.getX() + paddle.getWidth() &&
          ball.getX() + 10 > paddle.getX() &&
          ball.getY() < paddle.getY() + paddle.getHeight() &&
          ball.getY() + 10 > paddle.getY());
}

// Detect collision between ball and brick
bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  return (ball.getX() < brick.getX() + brick.getWidth() &&
          ball.getX() + 10 > brick.getX() &&
          ball.getY() < brick.getY() + brick.getHeight() &&
          ball.getY() + 10 > brick.getY());
}

// Detect collision between ball and walls
bool Collision::detectWallCollision(const Ball& ball, int width, int height) const {
  // Check if ball hits any of the boundaries
  return (ball.getX() <= 0 || 
          ball.getX() + 10 >= width ||
          ball.getY() <= 0 || 
          ball.getY() + 10 >= height);
}