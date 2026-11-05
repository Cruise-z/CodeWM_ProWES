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

#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules with a reference to the game map.
 * 
 * @param map The game map used for boundary checks and positioning.
 */
Rules::Rules(const Map& map)
    : map_(map) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid,
 * either because it's outside the map boundaries or because it
 * intersects with its own body.
 * 
 * @param snake_head The current position of the snake's head.
 * @param snake_body The current body positions of the snake.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const std::pair<int, int>& snake_head,
                           const std::vector<std::pair<int, int>>& snake_body) const {
    // Check if snake head is out of bounds
    if (!map_.isInBounds(snake_head)) {
        return true;
    }
    
    // Check if snake head collides with its own body
    // Skip the first element (head) since it's always at the head position
    auto head_it = std::find(snake_body.begin() + 1, snake_body.end(), snake_head);
    if (head_it != snake_body.end()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake_head The current position of the snake's head.
 * @param food_position The current position of the food.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::checkFoodConsumption(const std::pair<int, int>& snake_head,
                                 const std::pair<int, int>& food_position) const {
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method encapsulates the logic for updating game state
 * such as checking for collisions, food consumption, and
 * determining if the game should continue.
 * 
 * @param snake_head The current position of the snake's head.
 * @param snake_body The current body positions of the snake.
 * @param food_position The current position of the food.
 * @param is_game_over Reference to a boolean indicating game over state.
 * @param should_grow Reference to a boolean indicating if snake should grow.
 * @return bool True if the game state was updated successfully, false otherwise.
 */
bool Rules::updateGameState(const std::pair<int, int>& snake_head,
                            const std::vector<std::pair<int, int>>& snake_body,
                            const std::pair<int, int>& food_position,
                            bool* is_game_over,
                            bool* should_grow) const {
    if (!is_game_over || !should_grow) {
        return false;
    }
    
    // Check for collisions
    if (checkCollision(snake_head, snake_body)) {
        *is_game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake_head, food_position)) {
        *should_grow = true;
    } else {
        *should_grow = false;
    }
    
    *is_game_over = false;
    return true;
}