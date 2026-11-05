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
 * It ensures that food appears at valid locations on the game map
 * and can be consumed by the snake.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes food at a random position on the map.
     * 
     * @param map_size The dimensions of the game map.
     */
    explicit Food(const Point& map_size);

    /**
     * @brief Generates new food at a random valid position.
     * 
     * Ensures that the new food position does not overlap with
     * any snake body segments.
     * 
     * @param snake The current snake object to avoid overlapping with.
     * @param map_size The dimensions of the game map.
     */
    void generate(const Snake& snake, const Point& map_size);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed and prepares for generating new food.
     * This method is typically called when the snake head occupies
     * the same position as the food.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point The coordinates of the food item.
     */
    Point get_position() const;

    /**
     * @brief Checks if food is currently available.
     * 
     * @return bool True if food exists, false otherwise.
     */
    bool is_available() const;

 private:
    /** @brief The current position of the food item. */
    Point position_;
    
    /** @brief Flag indicating whether food is currently available. */
    bool available_;
    
    /** @brief Random number generator for food placement. */
    mutable std::mt19937 rng_;
};

#endif  // INCLUDE_FOOD_H_