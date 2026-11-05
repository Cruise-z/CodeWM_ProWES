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

/**
 * @brief Represents the food item in the game.
 * 
 * This class encapsulates the food's position and behavior such as
 * generation and consumption. It provides methods to manage the food's
 * state and retrieve its current position.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance at the specified position.
     * 
     * @param position The initial position of the food.
     */
    explicit Food(const std::vector<int>& position);

    /**
     * @brief Generates new food at the specified position.
     * 
     * This method places the food at a new location, typically after
     * it has been consumed by the snake.
     * 
     * @param position The new position for the food.
     */
    void Generate(const std::vector<int>& position);

    /**
     * @brief Consumes the current food item.
     * 
     * This method marks the food as consumed, which typically triggers
     * the generation of new food at a random location.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food.
     */
    const std::vector<int>& GetPosition() const;

private:
    // Current position of the food
    std::vector<int> position_;
};

#endif  // INCLUDE_FOOD_H_