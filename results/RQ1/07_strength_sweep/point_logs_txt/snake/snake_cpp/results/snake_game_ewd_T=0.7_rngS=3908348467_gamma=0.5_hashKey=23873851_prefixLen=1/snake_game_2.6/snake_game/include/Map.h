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

namespace snake_game {

// Represents a point on the game grid
using Position = std::pair<int, int>;

class Map {
 public:
  // Constructor initializes map with given dimensions
  explicit Map(int width = 20, int height = 20);

  // Draw the current state of the map
  void Draw() const;

  // Get the width of the map
  int GetWidth() const;

  // Get the height of the map
  int GetHeight() const;

  // Check if a position is within the bounds of the map
  bool IsInBounds(const Position& pos) const;

 private:
  // Width of the game map
  int width_;
  
  // Height of the game map
  int height_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_