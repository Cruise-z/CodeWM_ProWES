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
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position and provides methods
 * for generating new food and consuming existing food.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food at a default position.
     */
    Food();

    /**
     * @brief Generates new food at a random position.
     * 
     * Places the food at a new location within the game boundaries.
     * This method should be called when food needs to be replenished
     * after being consumed or when initializing the game.
     */
    void generate();

    /**
     * @brief Consumes the current food.
     * 
     * Marks the current food as eaten. After calling this method,
     * generate() should be called to place new food.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x and y coordinates of the food.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if food is currently active (not consumed).
     * 
     * @return true if food exists and hasn't been consumed, false otherwise.
     */
    bool is_active() const;

private:
    // Position of the food (x, y coordinates)
    std::pair<int, int> position_;
    
    // Flag indicating whether food is currently active
    bool active_;
};

#endif  // INCLUDE_FOOD_H_