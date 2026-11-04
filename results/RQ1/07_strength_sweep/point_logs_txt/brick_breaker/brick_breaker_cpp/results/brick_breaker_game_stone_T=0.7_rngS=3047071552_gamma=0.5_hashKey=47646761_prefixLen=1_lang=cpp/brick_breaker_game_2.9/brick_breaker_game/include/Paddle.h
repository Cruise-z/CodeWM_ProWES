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

#ifndef INCLUDE_PADDLE_H_
#define INCLUDE_PADDLE_H_

class Paddle {
 public:
  // Constructor initializes paddle with default position
  Paddle();

  // Move the paddle left
  void moveLeft();

  // Move the paddle right
  void moveRight();

  // Get the current x position of the paddle
  float getX() const;

  // Get the current y position of the paddle
  float getY() const;

  // Set the position of the paddle
  void setPosition(float x, float y);

  // Get the width of the paddle
  float getWidth() const;

  // Get the height of the paddle
  float getHeight() const;

 private:
  // Current position of the paddle
  float x_;
  float y_;

  // Dimensions of the paddle
  static constexpr float kWidth = 100.0f;
  static constexpr float kHeight = 20.0f;
};

#endif  // INCLUDE_PADDLE_H_