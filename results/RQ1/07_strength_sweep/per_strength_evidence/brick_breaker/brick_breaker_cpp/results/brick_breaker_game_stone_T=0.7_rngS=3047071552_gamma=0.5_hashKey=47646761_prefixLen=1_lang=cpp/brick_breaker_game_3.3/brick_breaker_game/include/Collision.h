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

#ifndef INCLUDE_COLLISION_H_
#define INCLUDE_COLLISION_H_

#include "Ball.h"
#include "Paddle.h"
#include "Brick.h"

class Collision {
 public:
  // Detect collision between ball and paddle
  bool detect(const Ball& ball, const Paddle& paddle) const;

  // Detect collision between ball and brick
  bool detect(const Ball& ball, const Brick& brick) const;

 private:
  // Helper function to check if two rectangles overlap
  bool rectanglesOverlap(int x1, int y1, int width1, int height1,
                         int x2, int y2, int width2, int height2) const;
};

#endif  // INCLUDE_COLLISION_H_