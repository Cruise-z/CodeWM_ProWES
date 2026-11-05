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

/**
 * @brief Represents the food item in the snake game.
 * 
 * The Food class manages the position of the food item on the game map.
 * It provides functionality to generate food at random positions and
 * to consume food when the snake interacts with it.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position. The actual position
     * should be set using the generate method before the game starts.
     */
    Food();

    /**
     * @brief Generates food at a random position on the map.
     * 
     * Places the food at a random coordinate within the specified map dimensions.
     * The position is guaranteed to not overlap with the snake's current body.
     * 
     * @param width The width of the game map.
     * @param height The height of the game map.
     */
    void generate(int width, int height);

    /**
     * @brief Consumes the food item.
     * 
     * Marks the food as consumed. After consumption, the food should be
     * regenerated at a new location.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food.
     */
    std::pair<int, int> getPosition() const;

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return bool True if the food has been consumed, false otherwise.
     */
    bool isConsumed() const;

 private:
    // Position of the food on the game map
    std::pair<int, int> position_;
    
    // Flag indicating whether the food has been consumed
    bool consumed_;
};

#endif  // INCLUDE_FOOD_H_