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
  float x_;      // X coordinate of the paddle's position
  float y_;      // Y coordinate of the paddle's position
  float width_;  // Width of the paddle
  float height_; // Height of the paddle
  float speed_;  // Speed of the paddle movement

 public:
  // Constructor with default values
  explicit Paddle(float x = 350.0f, float y = 550.0f, float width = 100.0f, float height = 10.0f, float speed = 5.0f);

  // Move the paddle left or right
  void move(float direction);

  // Getters for position
  float getPositionX() const;
  float getPositionY() const;

  // Setters for position
  void setPosition(float x, float y);

  // Getters for dimensions
  float getWidth() const;
  float getHeight() const;

  // Getter for speed
  float getSpeed() const;

  // Setter for speed
  void setSpeed(float speed);
};

#endif  // INCLUDE_PADDLE_H_