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

bool Collision::detect(const Ball& ball, const Paddle& paddle) const {
  return rectanglesOverlap(
      ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10
      paddle.getX(), paddle.getY(), paddle.getWidth(), paddle.getHeight());
}

bool Collision::detect(const Ball& ball, const Brick& brick) const {
  return rectanglesOverlap(
      ball.getX(), ball.getY(), 10, 10,  // Ball is 10x10
      brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
}

bool Collision::rectanglesOverlap(int x1, int y1, int width1, int height1,
                                  int x2, int y2, int width2, int height2) const {
  return (x1 < x2 + width2 && x1 + width1 > x2 && y1 < y2 + height2 && y1 + height1 > y2);
}