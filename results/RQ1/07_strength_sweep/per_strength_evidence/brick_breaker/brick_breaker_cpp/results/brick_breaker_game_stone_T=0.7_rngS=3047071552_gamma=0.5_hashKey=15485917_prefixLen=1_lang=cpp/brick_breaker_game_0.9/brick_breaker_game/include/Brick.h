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

  // Check if the brick is destroyed
  bool isDestroyed() const;

  // Get the current X position of the brick
  int getPositionX() const;

  // Get the current Y position of the brick
  int getPositionY() const;

  // Set the position of the brick
  void setPosition(int x, int y);

 private:
  // Brick's current X position
  int x_;

  // Brick's current Y position
  int y_;

  // Brick status - true if destroyed
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_