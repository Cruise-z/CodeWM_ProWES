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
  // Constructor initializes brick with default position and status
  Brick();

  // Get the current X position of the brick
  int getPositionX() const;

  // Get the current Y position of the brick
  int getPositionY() const;

  // Set the position of the brick
  void setPosition(int x, int y);

  // Get the width of the brick
  int getWidth() const;

  // Get the height of the brick
  int getHeight() const;

  // Check if the brick is destroyed
  bool isDestroyed() const;

  // Destroy the brick
  void destroy();

 private:
  // Brick position coordinates
  int x_;
  int y_;

  // Brick dimensions
  static constexpr int kWidth = 80;
  static constexpr int kHeight = 30;

  // Brick destruction status
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_