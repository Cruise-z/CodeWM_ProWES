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

#ifndef INCLUDE_MAP_H_
#define INCLUDE_MAP_H_

#include <vector>
#include <utility>

class Map {
 public:
  // Constructor that initializes the map with given width and height
  explicit Map(int width = 20, int height = 20);
  
  // Draw the map (for visualization purposes)
  void Draw() const;
  
  // Get the width of the map
  int GetWidth() const;
  
  // Get the height of the map
  int GetHeight() const;
  
  // Check if a given position is within the bounds of the map
  bool IsWithinBounds(const std::pair<int, int>& position) const;
  
  // Check if a given position is occupied by the snake
  bool IsSnakeOccupied(const std::pair<int, int>& position) const;

 private:
  // Width of the map
  int width_;
  
  // Height of the map
  int height_;
  
  // 2D grid representing the map state
  // 0 = empty, 1 = snake, 2 = food
  std::vector<std::vector<int>> grid_;
};

#endif  // INCLUDE_MAP_H_