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

  // Destroy the brick
  void destroy();

  // Check if the brick is destroyed
  bool isDestroyed() const;

  // Get the current x position of the brick
  float getX() const;

  // Get the current y position of the brick
  float getY() const;

  // Set the position of the brick
  void setPosition(float x, float y);

  // Get the width of the brick
  float getWidth() const;

  // Get the height of the brick
  float getHeight() const;

 private:
  // Current position of the brick
  float x_;
  float y_;

  // Dimensions of the brick
  static constexpr float kWidth = 80.0f;
  static constexpr float kHeight = 30.0f;

  // Status of the brick
  bool destroyed_;
};

#endif  // INCLUDE_BRICK_H_