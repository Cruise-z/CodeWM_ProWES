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
  // Constructor initializes map with default dimensions
  Map();
  
  // Draw the game map
  void Draw() const;
  
  // Get map width
  int GetWidth() const;
  
  // Get map height
  int GetHeight() const;
  
  // Check if position is within map boundaries
  bool IsWithinBounds(const std::pair<int, int>& pos) const;
  
  // Set map dimensions (for testing purposes)
  void SetDimensions(int width, int height);

 private:
  // Map dimensions
  int width_;
  int height_;
  
  // Map grid represented as a 2D vector
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_