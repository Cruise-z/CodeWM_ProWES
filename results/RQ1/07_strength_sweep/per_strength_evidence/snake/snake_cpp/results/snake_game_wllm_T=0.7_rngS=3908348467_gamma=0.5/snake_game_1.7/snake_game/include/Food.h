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
 * This class encapsulates the food's position and behavior
 * such as generation and consumption.
 */
class Food {
public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * @param position The initial position of the food.
     */
    explicit Food(const std::vector<int>& position);

    /**
     * @brief Generates new food at the specified position.
     * 
     * @param position The position where the food should be generated.
     */
    void Generate(const std::vector<int>& position);

    /**
     * @brief Consumes the current food item.
     * 
     * Marks the food as consumed. After consumption, the food should be
     * regenerated at a new position.
     */
    void Consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return A vector containing the x and y coordinates of the food.
     */
    const std::vector<int>& GetPosition() const;

    /**
     * @brief Checks if the food is currently consumed.
     * 
     * @return true if the food is consumed, false otherwise.
     */
    bool IsConsumed() const;

private:
    // Position of the food
    std::vector<int> position_;
    
    // Flag indicating if the food is consumed
    bool consumed_;
};

#endif  // INCLUDE_FOOD_H_