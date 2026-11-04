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
 * @brief Represents the food entity in the game.
 * 
 * The Food class manages the food's position on the game map.
 * It provides methods for generating new food at random locations
 * and consuming food when the snake interacts with it.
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
     * @brief Generates new food at a random location on the map.
     * 
     * Places the food at a new position, typically after it has been consumed
     * or at the start of the game.
     */
    void generate();

    /**
     * @brief Consumes the food.
     * 
     * Marks the food as consumed. This method is typically called when
     * the snake's head occupies the same position as the food.
     */
    void consume();

    /**
     * @brief Gets the current position of the food.
     * 
     * @return std::pair<int, int> The x,y coordinates of the food.
     */
    std::pair<int, int> get_position() const;

    /**
     * @brief Checks if the food is currently active (not consumed).
     * 
     * @return bool True if the food is active, false otherwise.
     */
    bool is_active() const;

private:
    // Position of the food on the game map
    std::pair<int, int> position_;
    
    // Whether the food is currently active (visible and consumable)
    bool is_active_;
    
    // Default initial position
    static constexpr int kDefaultX = 5;
    static constexpr int kDefaultY = 5;
};

#endif  // INCLUDE_FOOD_H_