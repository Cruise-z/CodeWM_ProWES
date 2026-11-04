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
 private:
  int x_;          // X coordinate of the brick's position
  int y_;          // Y coordinate of the brick's position
  static constexpr int kDefaultX = 100;   // Default X position
  static constexpr int kDefaultY = 100;   // Default Y position
  static constexpr int kWidth = 60;       // Width of the brick
  static constexpr int kHeight = 20;      // Height of the brick
  bool is_alive_;       // Flag indicating if the brick is alive

 public:
  // Constructor with default values
  Brick();
  
  // Destructor
  ~Brick() = default;
  
  // Destroy the brick
  void destroy();
  
  // Check if the brick is alive
  bool isAlive() const;
  
  // Getters for position
  int getPositionX() const;
  int getPositionY() const;
  
  // Setters for position
  void setPosition(int x, int y);
  
  // Getters for dimensions
  int getWidth() const;
  int getHeight() const;
};

#endif  // INCLUDE_BRICK_H_