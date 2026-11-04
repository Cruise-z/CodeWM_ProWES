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

// Forward declaration to avoid circular dependency
struct Position;

class Map {
 public:
  // Constructor initializes the map with given width and height
  explicit Map(int width, int height);

  // Deleted copy constructor and assignment operator to prevent copying
  Map(const Map&) = delete;
  Map& operator=(const Map&) = delete;

  // Draw the map (for visualization purposes)
  void Draw() const;

  // Get the width of the map
  int GetWidth() const;

  // Get the height of the map
  int GetHeight() const;

  // Check if a position is within the bounds of the map
  bool IsInBounds(const Position& position) const;

 private:
  // Width of the map
  int width_;

  // Height of the map
  int height_;

  // 2D grid representing the map
  std::vector<std::vector<char>> grid_;
};

#endif  // INCLUDE_MAP_H_