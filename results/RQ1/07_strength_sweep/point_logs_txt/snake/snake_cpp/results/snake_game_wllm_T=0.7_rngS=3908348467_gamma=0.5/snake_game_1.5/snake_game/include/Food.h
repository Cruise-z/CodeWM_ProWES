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
 * @brief Represents food in the game.
 * 
 * This class encapsulates the food's position and behavior
 * such as generation and consumption.
 */
class Food {
public:
    /**
     * @brief Construct a new Food object.
     * 
     * Initializes the food at the specified position.
     * 
     * @param position The initial position of the food.
     */
    explicit Food(const std::vector<int>& position);

    /**
     * @brief Generate new food at the specified position.
     * 
     * Replaces the current food position with a new one.
     * 
     * @param position The new position for the food.
     */
    void Generate(const std::vector<int>& position);

    /**
     * @brief Consume the food.
     * 
     * Marks the food as consumed. In a real implementation,
     * this might reset the food to a new position or mark it as inactive.
     */
    void Consume();

    /**
     * @brief Get the current position of the food.
     * 
     * @return std::vector<int> The x,y coordinates of the food.
     */
    const std::vector<int>& GetPosition() const;

private:
    // Current position of the food
    std::vector<int> position_;
};

#endif  // INCLUDE_FOOD_H_