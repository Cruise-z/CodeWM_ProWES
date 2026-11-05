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
#include <random>

/**
 * @brief Represents the food item in the game.
 * 
 * The Food class manages the generation and consumption of food items.
 * It provides functionality to generate food at random positions and
 * handle the consumption of food by the snake.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position (invalid).
     */
    Food();

    /**
     * @brief Generates food at a random valid position on the map.
     * 
     * This method generates a new food position that is not occupied
     * by the snake's body. It ensures that the food does not appear
     * on top of the snake.
     * 
     * @param map_width Width of the game map
     * @param map_height Height of the game map
     * @param snake Reference to the snake object to avoid generating food on snake
     */
    void generate(int map_width, int map_height, const Snake& snake);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the current food as consumed, which typically results in
     * generating a new food item at a different location.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point representing the food position
     */
    Point get_position() const;

 private:
    Point position_;  ///< Current position of the food
};

#endif  // INCLUDE_FOOD_H_