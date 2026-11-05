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

#include "Position.h"

/**
 * @brief Represents the food item in the Snake game
 * 
 * This class manages the food's position and provides functionality
 * for generating new food and consuming existing food.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance at the given position
     * @param position The initial position of the food
     */
    explicit Food(const Position& position);
    
    /**
     * @brief Generates new food at a random position on the map
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     */
    void generate(int map_width, int map_height);
    
    /**
     * @brief Consumes the current food item
     * 
     * This method marks the food as consumed and prepares it for
     * regeneration at a new location.
     */
    void consume();
    
    /**
     * @brief Gets the current position of the food
     * @return The position of the food
     */
    Position getPosition() const;
    
    /**
     * @brief Checks if the food is currently consumed
     * @return True if the food is consumed, false otherwise
     */
    bool isConsumed() const;

 private:
    /// @brief The current position of the food
    Position position_;
    
    /// @brief Flag indicating whether the food has been consumed
    bool consumed_;
};

#endif  // INCLUDE_FOOD_H_