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
 * @brief Represents the food item in the Snake game.
 * 
 * Manages the generation and consumption of food items on the game map.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * Initializes the food with a default position (0, 0).
     */
    Food();

    /**
     * @brief Generates a new food item at a random position on the map.
     * 
     * @param width Width of the game map
     * @param height Height of the game map
     * @param snake Reference to the snake to avoid generating food on top of it
     */
    void generate(int16_t width, int16_t height, const Snake& snake);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed. After consumption, the next call to
     * generate() will place food at a new location.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Position of the food item
     */
    Position get_position() const;

    /**
     * @brief Checks if food is currently available.
     * 
     * @return true if food is available, false otherwise
     */
    bool is_available() const;

 private:
    // Food properties
    Position position_;
    bool available_;
};

#endif  // INCLUDE_FOOD_H_