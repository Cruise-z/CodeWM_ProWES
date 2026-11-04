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

#include "Snake.h"
#include <utility>

/**
 * @brief Represents the food item in the Snake game
 * 
 * This class manages the food's position and provides functionality
 * for generating new food positions and consuming food items.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance at the specified position
     * 
     * @param position The initial position of the food
     */
    explicit Food(const Position& position);

    /**
     * @brief Generates a new random position for the food
     * 
     * This method generates a new valid position for the food,
     * ensuring it doesn't overlap with the snake's body.
     * 
     * @param snake The snake object to avoid overlapping with
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     */
    void generate(const Snake& snake, int map_width, int map_height);

    /**
     * @brief Consumes the food item
     * 
     * Marks the food as consumed, typically called when the snake
     * moves onto the food position.
     */
    void consume();

    /**
     * @brief Gets the current position of the food
     * 
     * @return Position of the food
     */
    Position getPosition() const;

    /**
     * @brief Checks if the food is currently active
     * 
     * @return true if the food is active (visible), false otherwise
     */
    bool isActive() const;

 private:
    /** @brief The current position of the food */
    Position position_;
    
    /** @brief Flag indicating whether the food is currently active */
    bool is_active_;
};

#endif  // INCLUDE_FOOD_H_