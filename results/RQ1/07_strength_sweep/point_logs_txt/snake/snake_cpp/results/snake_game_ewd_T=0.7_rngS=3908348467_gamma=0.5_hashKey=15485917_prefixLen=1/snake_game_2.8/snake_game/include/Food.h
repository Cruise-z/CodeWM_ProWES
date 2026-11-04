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
 * This class manages the food's position and behavior, including
 * generating new food at random locations and consuming food when
 * the snake eats it.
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
     * @brief Generates new food at the specified position.
     * 
     * @param position The position where the food should be generated
     */
    void generate(const Point& position);

    /**
     * @brief Consumes the current food item.
     * 
     * This method marks the food as consumed, typically resetting its position
     * to a new random location.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return Point The current position of the food
     */
    Point getPosition() const;

 private:
    /// @brief The current position of the food
    Point position_;
};

#endif  // INCLUDE_FOOD_H_