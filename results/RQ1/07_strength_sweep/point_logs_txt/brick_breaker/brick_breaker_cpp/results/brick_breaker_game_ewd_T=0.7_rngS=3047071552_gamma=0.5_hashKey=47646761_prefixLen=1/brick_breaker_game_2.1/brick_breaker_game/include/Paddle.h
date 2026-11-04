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
  float x_;         // X position of the paddle
  float y_;         // Y position of the paddle
  float width_;     // Width of the paddle
  float height_;    // Height of the paddle
  float speed_;     // Movement speed of the paddle

 public:
  // Constructor with default values
  explicit Paddle(float x = 0.0f, float y = 0.0f, float width = 60.0f, float height = 10.0f, float speed = 5.0f);

  // Move the paddle left
  void moveLeft();

  // Move the paddle right
  void moveRight();

  // Getters
  float getX() const;
  float getY() const;
  float getWidth() const;
  float getHeight() const;

  // Setters
  void setPosition(float x, float y);
  void setSize(float width, float height);
  void setSpeed(float speed);
};

#endif  // INCLUDE_PADDLE_H_