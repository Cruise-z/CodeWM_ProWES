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
  int x_;      // X coordinate of the brick's top-left corner
  int y_;      // Y coordinate of the brick's top-left corner
  int width_;  // Width of the brick
  int height_; // Height of the brick
  bool alive_; // Whether the brick is still present

 public:
  // Constructor with default values
  explicit Brick(int x = 0, int y = 0, int width = 0, int height = 0);
  
  // Delete copy constructor and assignment operator
  Brick(const Brick&) = delete;
  Brick& operator=(const Brick&) = delete;

  // Mark the brick as destroyed
  void destroy();

  // Check if the brick is still alive
  bool isAlive() const;

  // Getters
  int getX() const;
  int getY() const;
  int getWidth() const;
  int getHeight() const;
};

#endif  // INCLUDE_BRICK_H_