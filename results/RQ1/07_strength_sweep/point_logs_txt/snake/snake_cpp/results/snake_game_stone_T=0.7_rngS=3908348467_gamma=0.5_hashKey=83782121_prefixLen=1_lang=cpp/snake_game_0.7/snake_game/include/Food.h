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
 * @brief Represents the food item in the game.
 * 
 * The Food class handles the generation and consumption of food items.
 * It provides methods to generate new food at random locations and to
 * consume existing food when the snake interacts with it.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random location.
     * 
     * This method places food at a random valid position on the game map,
     * ensuring it doesn't overlap with the snake's current position.
     */
    void Generate();

    /**
     * @brief Consumes the current food item.
     * 
     * This method marks the current food as consumed and prepares for
     * generating new food. It should be called when the snake eats the food.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food.
     */
    std::pair<int, int> GetPosition() const;

    /**
     * @brief Checks if food is currently present on the game map.
     * 
     * @return bool True if food exists, false otherwise.
     */
    bool IsPresent() const;

private:
    // Position of the food item (x, y coordinates)
    std::pair<int, int> position_;
    
    // Flag indicating whether food is currently present
    bool present_;
};

#endif  // INCLUDE_FOOD_H_