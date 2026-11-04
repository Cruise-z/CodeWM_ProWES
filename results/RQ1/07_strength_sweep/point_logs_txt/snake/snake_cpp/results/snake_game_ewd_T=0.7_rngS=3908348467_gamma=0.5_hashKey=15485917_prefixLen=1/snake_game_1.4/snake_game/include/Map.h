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

/**
 * @brief Represents the game map defining boundaries and constraints.
 * 
 * The Map class manages the dimensions of the game area and provides
 * functionality for drawing the map. It defines the playable area
 * where the snake can move and interact with food.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * Initializes the map with specified width and height dimensions.
     * Default values are set for width and height to ensure the map
     * always has valid dimensions.
     * 
     * @param width The width of the map (default: 20)
     * @param height The height of the map (default: 20)
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Gets the width of the map.
     * 
     * @return int The width of the map in cells
     */
    int getWidth() const;

    /**
     * @brief Gets the height of the map.
     * 
     * @return int The height of the map in cells
     */
    int getHeight() const;

    /**
     * @brief Draws the current state of the map.
     * 
     * This method could be used to render the map visually or log its state.
     * Implementation details depend on the rendering system being used.
     */
    void draw() const;

 private:
    /// @brief The width of the game map in cells
    int width_;
    
    /// @brief The height of the game map in cells
    int height_;
};

#endif  // INCLUDE_MAP_H_