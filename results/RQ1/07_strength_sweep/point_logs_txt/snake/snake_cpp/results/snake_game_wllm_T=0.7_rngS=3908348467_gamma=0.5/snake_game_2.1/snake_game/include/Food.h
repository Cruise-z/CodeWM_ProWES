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

#ifndef INCLUDE_FOOD_H_
#define INCLUDE_FOOD_H_

#include <utility>
#include <random>

/**
 * @brief Represents the food item in the game.
 * 
 * This class handles the generation and consumption of food items.
 * Food is represented as a single coordinate pair on the game map.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a random position within the game map.
     * 
     * @param map_width Width of the game map.
     * @param map_height Height of the game map.
     */
    Food(int map_width = 20, int map_height = 20);

    /**
     * @brief Generates new food at a random position.
     * 
     * Places the food at a random coordinate within the game map,
     * ensuring it doesn't overlap with the snake's current position.
     * 
     * @param snake_positions Current positions of the snake segments.
     * @param map_width Width of the game map.
     * @param map_height Height of the game map.
     */
    void Generate(const std::vector<std::pair<int, int>>& snake_positions, 
                  int map_width = 20, int map_height = 20);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed. After consumption, the food should be
     * regenerated before the next use.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * Returns the coordinate pair representing the position of the food.
     * 
     * @return std::pair<int, int> Position of the food item.
     */
    std::pair<int, int> GetPosition() const;

    /**
     * @brief Checks if the food has been consumed.
     * 
     * Determines whether the current food item is still available for consumption.
     * 
     * @return bool True if food is consumed, false otherwise.
     */
    bool IsConsumed() const;

private:
    // Position of the food item
    std::pair<int, int> position_;
    
    // Flag indicating if the food has been consumed
    bool is_consumed_;
    
    // Random number generator for food placement
    std::mt19937 rng_;
    
    // Map dimensions
    int map_width_;
    int map_height_;
};

#endif  // INCLUDE_FOOD_H_