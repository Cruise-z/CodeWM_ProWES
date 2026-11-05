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
 * This class handles the generation and consumption of food items.
 * Food is represented as a single (x, y) coordinate on the game map.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a default position. The actual position
     * should be set by calling Generate() method.
     */
    Food();

    /**
     * @brief Generates food at a random position on the map.
     * 
     * This method places the food at a new random location, avoiding
     * positions occupied by the snake's body.
     * 
     * @param map_width Width of the game map.
     * @param map_height Height of the game map.
     * @param snake_positions Current positions of the snake's body segments.
     */
    void Generate(int map_width, int map_height, 
                 const std::vector<std::pair<int, int>>& snake_positions);

    /**
     * @brief Consumes the food and marks it as eaten.
     * 
     * This method is called when the snake eats the food. After consumption,
     * the food position becomes invalid until the next Generate() call.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The (x, y) coordinates of the food,
     *         or (-1, -1) if the food has been consumed.
     */
    std::pair<int, int> GetPosition() const;

    /**
     * @brief Checks if the food is currently available.
     * 
     * @return bool True if the food is available (not consumed), false otherwise.
     */
    bool IsAvailable() const;

private:
    // Food position represented as (x, y) coordinates
    std::pair<int, int> position_;
    
    // Flag indicating whether food is currently available
    bool is_available_;
};

#endif  // INCLUDE_FOOD_H_