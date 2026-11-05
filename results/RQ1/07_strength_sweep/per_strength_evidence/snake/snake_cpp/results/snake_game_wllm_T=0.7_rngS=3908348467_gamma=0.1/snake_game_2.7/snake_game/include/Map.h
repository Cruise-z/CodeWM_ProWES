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

#include "Snake.h"
#include "Food.h"
#include <vector>
#include <utility>

/// @brief Represents the game map/boundary with dimensions and drawing capabilities
class Map {
 public:
  /// @brief Default constructor that initializes a map with default dimensions
  Map();
  
  /// @brief Constructor that initializes a map with specified dimensions
  /// @param width Width of the map
  /// @param height Height of the map
  Map(int width, int height);
  
  /// @brief Draws the current state of the map including snake and food
  /// @param snake The snake to draw on the map
  /// @param food The food to draw on the map
  void draw(const Snake& snake, const Food& food) const;
  
  /// @brief Gets the width of the map
  /// @return Width of the map
  int get_width() const;
  
  /// @brief Gets the height of the map
  /// @return Height of the map
  int get_height() const;
  
  /// @brief Checks if a given point is within the map boundaries
  /// @param point The point to check
  /// @return True if point is within bounds, false otherwise
  bool is_within_bounds(const Point& point) const;
  
  /// @brief Checks if a given point collides with the snake
  /// @param point The point to check
  /// @param snake The snake to check against
  /// @return True if collision occurs, false otherwise
  bool check_snake_collision(const Point& point, const Snake& snake) const;

 private:
  /// @brief Width of the game map
  int width_;
  
  /// @brief Height of the game map
  int height_;
  
  /// @brief Vector storing all points that represent the snake's body (excluding head)
  std::vector<Point> snake_body_points_;
};

#endif  // INCLUDE_MAP_H_