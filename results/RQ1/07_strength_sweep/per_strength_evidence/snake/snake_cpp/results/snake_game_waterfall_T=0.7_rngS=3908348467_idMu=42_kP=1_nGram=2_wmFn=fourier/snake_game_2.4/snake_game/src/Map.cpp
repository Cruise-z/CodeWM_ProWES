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

#include "Map.h"

/**
 * @brief Construct a new Map object.
 *
 * Initializes the map with default dimensions.
 */
Map::Map() : width_(kDefaultWidth), height_(kDefaultHeight) {}

/**
 * @brief Get the width of the map.
 *
 * @return int The width of the map.
 */
int Map::GetWidth() const {
  return width_;
}

/**
 * @brief Get the height of the map.
 *
 * @return int The height of the map.
 */
int Map::GetHeight() const {
  return height_;
}

/**
 * @brief Draw the game map.
 *
 * This method could be used to render the map visually.
 * For now, it's a placeholder for potential visualization logic.
 */
void Map::Draw() const {
  // Placeholder implementation for drawing the map
  // In a real implementation, this might render the map to console or a GUI
}