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

namespace snake_game {

/// @brief Represents the game map with boundaries
class Map {
 public:
  /// @brief Position type alias
  using Position = std::pair<int, int>;

  /// @brief Construct a new Map object with default boundaries
  Map();

  /// @brief Set the map boundaries
  /// @param min_pos Minimum boundary coordinates
  /// @param max_pos Maximum boundary coordinates
  void set_boundaries(const Position& min_pos, const Position& max_pos);

  /// @brief Check if a given position collides with map boundaries
  /// @param position Position to check
  /// @return True if position is outside boundaries, false otherwise
  bool check_collision(const Position& position) const;

  /// @brief Draw the game map (placeholder for rendering logic)
  void draw() const;

 private:
  /// @brief Minimum boundary coordinates
  Position min_boundary_;

  /// @brief Maximum boundary coordinates
  Position max_boundary_;
};

}  // namespace snake_game

#endif  // INCLUDE_MAP_H_