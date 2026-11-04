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
  // Constructor initializes the snake with a starting position
  explicit Snake(std::pair<int, int> start_position = {0, 0});

  // Move the snake in the given direction
  void Move(int dx, int dy);

  // Grow the snake by adding a new segment at the tail
  void Grow();

  // Get the current position of the snake's head
  std::pair<int, int> GetHeadPosition() const;

  // Get the current length of the snake
  size_t GetLength() const;

  // Set the position of the snake's head
  void SetPosition(int x, int y);

 private:
  // Snake body segments represented as coordinates
  std::vector<std::pair<int, int>> body_;
};

#endif  // INCLUDE_SNAKE_H_