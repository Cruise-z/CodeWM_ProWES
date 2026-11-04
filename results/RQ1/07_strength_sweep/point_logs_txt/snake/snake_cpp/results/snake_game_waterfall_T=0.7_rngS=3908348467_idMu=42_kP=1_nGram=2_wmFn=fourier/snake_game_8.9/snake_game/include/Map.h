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

/**
 * @brief Represents the game map in the Snake game.
 *
 * This class manages the map dimensions and provides methods for drawing
 * the game elements on the map.
 */
class Map {
 public:
    /**
     * @brief Construct a new Map object.
     *
     * @param width Width of the map
     * @param height Height of the map
     */
    Map(int width = 10, int height = 10);

    /**
     * @brief Draw the current game state on the map.
     *
     * This method is responsible for rendering the map with all game elements.
     */
    void Draw() const;

    /**
     * @brief Get the width of the map.
     *
     * @return Width of the map
     */
    int GetWidth() const;

    /**
     * @brief Get the height of the map.
     *
     * @return Height of the map
     */
    int GetHeight() const;

 private:
    int width_;   ///< Width of the map
    int height_;  ///< Height of the map
};

#endif  // INCLUDE_MAP_H_