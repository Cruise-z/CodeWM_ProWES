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
  return rectanglesIntersect(
    ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10
    paddle.getX(), paddle.getY(), 
    Paddle::kDefaultWidth, Paddle::kDefaultHeight
  );
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  return rectanglesIntersect(
    ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10
    brick.getX(), brick.getY(), 
    Brick::kDefaultWidth, Brick::kDefaultHeight
  );
}

bool Collision::rectanglesIntersect(int x1, int y1, int w1, int h1, 
                                   int x2, int y2, int w2, int h2) const {
  return (x1 < x2 + w2 && x1 + w1 > x2 && y1 < y2 + h2 && y1 + h1 > y2);
}