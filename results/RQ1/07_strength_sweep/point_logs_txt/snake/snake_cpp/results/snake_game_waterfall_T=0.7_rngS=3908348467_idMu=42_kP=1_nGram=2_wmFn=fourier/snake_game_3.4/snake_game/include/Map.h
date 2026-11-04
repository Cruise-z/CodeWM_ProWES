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
#include "Snake.h"
#include "Food.h"

class Map {
 public:
  // Constructor initializes the map with given width and height
  explicit Map(int width, int height);

  // Deleted copy constructor and assignment operator
  Map(const Map&) = delete;
  Map& operator=(const Map&) = delete;

  // Get the width of the map
  int GetWidth() const;

  // Get the height of the map
  int GetHeight() const;

  // Check if a given point is within the map boundaries
  bool IsWithinBounds(const Point& point) const;

  // Draw the current state of the map (snake, food)
  void Draw(const Snake& snake, const Food& food) const;

 private:
  // Width of the map
  int width_;
  
  // Height of the map
  int height_;
};

#endif  // INCLUDE_MAP_H_