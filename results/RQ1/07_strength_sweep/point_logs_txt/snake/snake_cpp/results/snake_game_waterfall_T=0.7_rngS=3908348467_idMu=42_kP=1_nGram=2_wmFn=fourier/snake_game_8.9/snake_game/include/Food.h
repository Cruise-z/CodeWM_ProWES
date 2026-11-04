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

#include <utility>

/**
 * @brief Represents food in the Snake game.
 *
 * This class manages the food's position and generation logic.
 */
class Food {
 public:
    /**
     * @brief Construct a new Food object.
     *
     * Initializes food at a random position on the map.
     */
    Food();

    /**
     * @brief Generate new food at a random position.
     *
     * @param max_x Maximum x coordinate for food placement
     * @param max_y Maximum y coordinate for food placement
     */
    void Generate(int max_x, int max_y);

    /**
     * @brief Consume the current food.
     *
     * Marks the food as consumed, ready for regeneration.
     */
    void Consume();

    /**
     * @brief Get the current position of the food.
     *
     * @return Pair of coordinates representing food position
     */
    std::pair<int, int> GetPosition() const;

    /**
     * @brief Check if food has been consumed.
     *
     * @return True if food is consumed, false otherwise
     */
    bool IsConsumed() const;

 private:
    std::pair<int, int> position_;  ///< Current food position
    bool consumed_;                 ///< Flag indicating if food is consumed
};

#endif  // INCLUDE_FOOD_H_