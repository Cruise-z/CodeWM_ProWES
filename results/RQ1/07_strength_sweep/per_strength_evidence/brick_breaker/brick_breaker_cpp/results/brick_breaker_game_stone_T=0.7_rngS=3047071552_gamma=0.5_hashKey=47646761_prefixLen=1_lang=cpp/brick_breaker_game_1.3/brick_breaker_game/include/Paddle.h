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
  // Default constructor
  Paddle();

  // Move the paddle to the left
  void moveLeft();

  // Move the paddle to the right
  void moveRight();

  // Get the x-coordinate of the paddle's position
  int getPositionX() const;

  // Get the y-coordinate of the paddle's position
  int getPositionY() const;

  // Set the paddle's position
  void setPosition(int x, int y);

 private:
  // Paddle's x-coordinate position
  int x_;

  // Paddle's y-coordinate position
  int y_;

  // Paddle's width
  static constexpr int kWidth_ = 80;

  // Paddle's height
  static constexpr int kHeight_ = 10;
};

#endif  // INCLUDE_PADDLE_H_