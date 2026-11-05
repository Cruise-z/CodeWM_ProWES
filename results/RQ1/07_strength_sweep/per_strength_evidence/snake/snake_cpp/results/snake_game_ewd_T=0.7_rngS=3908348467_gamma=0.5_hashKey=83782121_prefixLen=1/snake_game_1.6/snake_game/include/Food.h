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

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the food's position and provides methods for
 * generating new food items and consuming them.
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
     * @brief Generates a new food item at a random position.
     * 
     * Places the food at a new location within the game map boundaries.
     * This method is typically called when the snake consumes the current food.
     */
    void generate();

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed, typically triggering the generation of new food.
     * This method is called when the snake moves onto the food's position.
     */
    void consume();

    /**
     * @brief Checks if the food has been consumed.
     * 
     * @return bool True if the food has been consumed, false otherwise.
     */
    bool isConsumed() const;

private:
    bool consumed_;  ///< Flag indicating whether the food has been consumed
};

#endif  // INCLUDE_FOOD_H_