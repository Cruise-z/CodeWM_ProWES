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

#ifndef INCLUDE_BRICK_H_
#define INCLUDE_BRICK_H_

class Brick {
 public:
  // Default constructor
  Brick();

  // Destroy the brick
  void destroy();

  // Check if the brick is alive
  bool isAlive() const;

  // Set the brick's position
  void setPosition(int x, int y);

  // Get the brick's current x position
  int getX() const;

  // Get the brick's current y position
  int getY() const;

 private:
  // Brick position
  int x_;
  int y_;

  // Brick state
  bool is_alive_;
};

#endif  // INCLUDE_BRICK_H_