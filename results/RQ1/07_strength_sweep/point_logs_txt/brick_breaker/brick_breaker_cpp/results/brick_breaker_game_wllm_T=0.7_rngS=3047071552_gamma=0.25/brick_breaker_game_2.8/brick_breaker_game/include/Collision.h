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

class Ball;
class Paddle;
class Brick;

class Collision {
 public:
  // Default constructor
  Collision() = default;

  // Destructor
  ~Collision() = default;

  // Delete copy constructor and assignment operator to prevent copying
  Collision(const Collision&) = delete;
  Collision& operator=(const Collision&) = delete;

  // Detect collision between ball and paddle
  static bool detect(const Ball& ball, const Paddle& paddle);

  // Detect collision between ball and brick
  static bool detect(const Ball& ball, const Brick& brick);

  // Detect collision between ball and walls (left/right/top/bottom)
  static bool detectWallCollision(const Ball& ball);
};

#endif  // INCLUDE_COLLISION_H_