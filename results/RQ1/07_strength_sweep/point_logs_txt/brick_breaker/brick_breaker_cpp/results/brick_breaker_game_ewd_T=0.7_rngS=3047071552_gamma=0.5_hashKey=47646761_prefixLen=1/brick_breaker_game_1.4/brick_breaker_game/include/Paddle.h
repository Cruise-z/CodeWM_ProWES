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
  int x_;          // X coordinate of the paddle's position
  int y_;          // Y coordinate of the paddle's position
  static constexpr int kDefaultX = 350;   // Default X position
  static constexpr int kDefaultY = 550;   // Default Y position
  static constexpr int kWidth = 100;      // Width of the paddle
  static constexpr int kHeight = 10;      // Height of the paddle
  static constexpr int kSpeed = 10;       // Speed of paddle movement

 public:
  // Constructor with default values
  Paddle();
  
  // Destructor
  ~Paddle() = default;
  
  // Move the paddle to the left
  void moveLeft();
  
  // Move the paddle to the right
  void moveRight();
  
  // Getters for position
  int getPositionX() const;
  int getPositionY() const;
  
  // Setters for position
  void setPosition(int x, int y);
  
  // Getters for dimensions
  int getWidth() const;
  int getHeight() const;
};

#endif  // INCLUDE_PADDLE_H_