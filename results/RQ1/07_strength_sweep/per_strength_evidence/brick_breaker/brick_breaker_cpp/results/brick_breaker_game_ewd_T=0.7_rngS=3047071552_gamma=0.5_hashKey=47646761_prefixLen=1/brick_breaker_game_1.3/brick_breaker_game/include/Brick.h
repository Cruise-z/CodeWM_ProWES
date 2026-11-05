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

  // Get the x-coordinate of the brick's position
  int getPositionX() const;

  // Get the y-coordinate of the brick's position
  int getPositionY() const;

  // Set the brick's position
  void setPosition(int x, int y);

 private:
  // Brick's x-coordinate position
  int x_;

  // Brick's y-coordinate position
  int y_;

  // Brick's width
  static constexpr int kWidth_ = 60;

  // Brick's height
  static constexpr int kHeight_ = 20;

  // Brick's destroyed state
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_