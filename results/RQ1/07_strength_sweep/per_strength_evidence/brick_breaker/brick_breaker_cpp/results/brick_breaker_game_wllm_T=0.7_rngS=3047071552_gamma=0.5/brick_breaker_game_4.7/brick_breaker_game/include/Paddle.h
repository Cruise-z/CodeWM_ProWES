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
  int x_;      // X coordinate of the paddle's top-left corner
  int y_;      // Y coordinate of the paddle's top-left corner
  int width_;  // Width of the paddle
  int height_; // Height of the paddle

 public:
  // Constructor with default values
  explicit Paddle(int x = 0, int y = 0, int width = 0, int height = 0);
  
  // Delete copy constructor and assignment operator
  Paddle(const Paddle&) = delete;
  Paddle& operator=(const Paddle&) = delete;

  // Move the paddle horizontally
  void move(int delta_x);

  // Getters
  int getX() const;
  int getY() const;
  int getWidth() const;
  int getHeight() const;
};

#endif  // INCLUDE_PADDLE_H_