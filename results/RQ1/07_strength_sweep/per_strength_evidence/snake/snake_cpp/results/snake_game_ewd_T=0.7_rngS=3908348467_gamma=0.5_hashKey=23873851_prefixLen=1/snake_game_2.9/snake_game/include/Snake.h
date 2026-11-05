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

#ifndef INCLUDE_SNAKE_H_
#define INCLUDE_SNAKE_H_

#include <vector>
#include <utility>

class Snake {
 public:
  // Constructor initializes snake with default position and length
  Snake();

  // Move the snake in the current direction
  void move();

  // Grow the snake by adding a new segment at the tail
  void grow();

  // Set the position of the snake's head
  void set_position(const std::pair<int, int>& pos);

  // Get the current position of the snake's head
  std::pair<int, int> get_position() const;

  // Get the current length of the snake
  int get_length() const;

 private:
  // Snake body segments represented as vector of positions
  std::vector<std::pair<int, int>> body_;

  // Current direction of movement (0: up, 1: right, 2: down, 3: left)
  int direction_;

  // Default initial length of the snake
  static constexpr int kDefaultLength = 1;
};

#endif  // INCLUDE_SNAKE_H_