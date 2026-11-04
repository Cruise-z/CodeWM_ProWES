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

#include <vector>
#include <cstdint>

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the position of the food item and provides
 * functionality for generating new food at random locations and
 * consuming food when the snake touches it.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a specified position.
     * 
     * @param position The initial position of the food
     */
    explicit Food(const std::vector<std::int32_t>& position);

    /**
     * @brief Generates new food at a random position.
     * 
     * Updates the food's position to a new random location.
     * This method is typically called when the snake consumes the current food.
     * 
     * @param map_width The width of the game map
     * @param map_height The height of the game map
     */
    void generate(std::int32_t map_width, std::int32_t map_height);

    /**
     * @brief Consumes the food.
     * 
     * Marks the food as consumed. Typically called when the snake moves
     * to the food's position.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food
     */
    const std::vector<std::int32_t>& get_position() const;

    /**
     * @brief Checks if the food is currently consumed.
     * 
     * @return true if the food has been consumed, false otherwise
     */
    bool is_consumed() const;

private:
    /// The position of the food on the game map
    std::vector<std::int32_t> position_;
    
    /// Flag indicating whether the food has been consumed
    bool is_consumed_;
};

#endif  // INCLUDE_FOOD_H_