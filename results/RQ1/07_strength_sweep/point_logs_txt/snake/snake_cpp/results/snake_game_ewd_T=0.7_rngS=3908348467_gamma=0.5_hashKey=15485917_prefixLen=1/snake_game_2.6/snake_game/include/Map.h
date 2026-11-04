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
 * @brief Represents the game map/boundary.
 * 
 * The Map class defines the boundaries of the game world and provides
 * functionality for drawing the map and checking if positions are within
 * the map boundaries.
 */
class Map {
 public:
    /**
     * @brief Constructs a new Map instance.
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     */
    Map(int width = 20, int height = 20);

    /**
     * @brief Gets the width of the game map.
     * 
     * @return int representing the width of the map
     */
    int get_width() const;

    /**
     * @brief Gets the height of the game map.
     * 
     * @return int representing the height of the map
     */
    int get_height() const;

    /**
     * @brief Checks if a given point is within the map boundaries.
     * 
     * @param point Point to check
     * @return true if point is within map boundaries, false otherwise
     */
    bool is_within_boundaries(const Point& point) const;

    /**
     * @brief Draws the current state of the map.
     * 
     * This method is responsible for rendering the game map, including
     * boundaries and any other visual elements.
     */
    void draw() const;

 private:
    int width_;   ///< Width of the game map
    int height_;  ///< Height of the game map
};

#endif  // INCLUDE_MAP_H_