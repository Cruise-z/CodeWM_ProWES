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
 private:
  float x_;     // X coordinate of the paddle's position
  float y_;     // Y coordinate of the paddle's position
  float width_; // Width of the paddle
  float height_; // Height of the paddle
  float speed_; // Speed of the paddle movement

 public:
  // Constructor initializes the paddle at the bottom center with default size and speed
  Paddle();

  // Move the paddle left or right
  void move(float direction);

  // Get the current X position of the paddle
  float getPositionX() const;

  // Get the current Y position of the paddle
  float getPositionY() const;

  // Set the position of the paddle
  void setPosition(float x, float y);

  // Get the width of the paddle
  float getWidth() const;

  // Get the height of the paddle
  float getHeight() const;

  // Get the speed of the paddle
  float getSpeed() const;
};

#endif  // INCLUDE_PADDLE_H_