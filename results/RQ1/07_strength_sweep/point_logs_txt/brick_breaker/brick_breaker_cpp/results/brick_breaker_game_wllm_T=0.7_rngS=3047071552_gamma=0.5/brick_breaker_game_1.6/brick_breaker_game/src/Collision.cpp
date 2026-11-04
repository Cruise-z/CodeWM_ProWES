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
  // Simple axis-aligned bounding box collision detection
  int ball_right = ball.getPositionX() + 10;  // Assuming ball width is 10
  int ball_bottom = ball.getPositionY() + 10; // Assuming ball height is 10
  int paddle_right = entity.getPositionX() + 80; // Assuming paddle width is 80
  int paddle_bottom = entity.getPositionY() + 10; // Assuming paddle height is 10

  return ball.getPositionX() < paddle_right &&
         ball_right > entity.getPositionX() &&
         ball.getPositionY() < paddle_bottom &&
         ball_bottom > entity.getPositionY();
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  // Simple axis-aligned bounding box collision detection
  int ball_right = ball.getPositionX() + 10;  // Assuming ball width is 10
  int ball_bottom = ball.getPositionY() + 10; // Assuming ball height is 10
  int brick_right = brick.getPositionX() + 40; // Assuming brick width is 40
  int brick_bottom = brick.getPositionY() + 20; // Assuming brick height is 20

  return ball.getPositionX() < brick_right &&
         ball_right > brick.getPositionX() &&
         ball.getPositionY() < brick_bottom &&
         ball_bottom > brick.getPositionY();
}