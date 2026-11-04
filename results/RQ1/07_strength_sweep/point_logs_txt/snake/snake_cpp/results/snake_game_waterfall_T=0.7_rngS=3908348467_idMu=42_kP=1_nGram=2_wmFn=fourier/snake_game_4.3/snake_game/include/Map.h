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

#include <utility>

class Map {
 public:
  // Default constructor
  Map();

  // Constructor with specified dimensions
  explicit Map(std::pair<int, int> dimensions);

  // Draw the map (for visualization purposes)
  void Draw() const;

  // Get the dimensions of the map
  std::pair<int, int> GetDimensions() const;

  // Check if a position is within the map boundaries
  bool IsWithinBounds(const std::pair<int, int>& position) const;

 private:
  // Dimensions of the map (width, height)
  std::pair<int, int> dimensions_;
};

#endif  // INCLUDE_MAP_H_