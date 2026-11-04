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

class Map;

/**
 * @brief Represents the food item in the Snake game.
 * 
 * This class manages the food's position and lifecycle within the game.
 */
class Food {
 public:
    /**
     * @brief Constructs a new Food instance.
     * 
     * @param position The initial position of the food (x, y)
     */
    explicit Food(std::pair<int, int> position);

    /**
     * @brief Generates new food at a random valid position on the map.
     * 
     * @param map The game map used to determine valid positions
     */
    void generate(const Map& map);

    /**
     * @brief Consumes the food, making it inactive.
     * 
     * This method is called when the snake eats the food.
     */
    void consume();

    /**
     * @brief Checks if the food is currently active.
     * 
     * @return true if the food is active and visible, false otherwise
     */
    bool is_active() const;

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x, y coordinates of the food
     */
    std::pair<int, int> get_position() const;

 private:
    std::pair<int, int> position_;  ///< Current position of the food
    bool active_;                   ///< Flag indicating if food is currently active
};

#endif  // INCLUDE_FOOD_H_