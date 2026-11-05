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
 * @brief Represents food in the Snake game
 * 
 * This class manages the food's position and provides functionality
 * for generating new food and consuming existing food.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance at the specified position
     * @param position The initial position of the food
     */
    explicit Food(const Position& position);

    /**
     * @brief Generates new food at a random position
     * @param snake The snake object to avoid placing food on top of
     * @param map The map object to define valid placement area
     */
    void generate(const Snake& snake, const Map& map);

    /**
     * @brief Consumes the food, marking it as eaten
     * 
     * After consumption, the food should no longer be visible or usable.
     * This method may reset the food to an invalid state or mark it as consumed.
     */
    void consume();

    /**
     * @brief Gets the current position of the food
     * @return The position of the food
     */
    Position getPosition() const;

    /**
     * @brief Checks if the food has been consumed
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