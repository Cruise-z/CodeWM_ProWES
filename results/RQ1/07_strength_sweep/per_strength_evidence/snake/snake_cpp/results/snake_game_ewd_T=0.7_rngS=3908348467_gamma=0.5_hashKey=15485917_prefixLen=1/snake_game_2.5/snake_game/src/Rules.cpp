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
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * This method determines whether the snake's head position is outside the
 * map boundaries or if it has collided with its own body.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.getHeadPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head_position)) {
        return true;
    }
    
    // Check if head collides with body (excluding head itself)
    auto body_segments = snake.getBodySegments();
    return std::any_of(body_segments.begin() + 1, body_segments.end(),
                       [&head_position](const std::pair<int, int>& segment) {
                           return segment.first == head_position.first && 
                                  segment.second == head_position.second;
                       });
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * This method determines whether the snake's head is at the same position
 * as the food, indicating food consumption.
 * 
 * @param snake The snake that might consume food
 * @param food The food to check for consumption
 * @return true if the food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position
    auto snake_head = snake.getHeadPosition();
    
    // Get the food position
    auto food_position = food.getPosition();
    
    // Check if snake head is at the same position as food
    return positions_equal(snake_head, food_position);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method performs necessary state updates such as growing the snake
 * when food is consumed, and handling game over conditions when collisions occur.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food whose state needs updating
 * @param map The map for boundary checks
 * @param game_over Reference to a boolean indicating if the game is over
 * @return true if the game should continue, false if it should end
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over = true;
        return false;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map);
    }
    
    return true;
}

/**
 * @brief Helper method to check if two positions are equal
 * 
 * @param pos1 First position to compare
 * @param pos2 Second position to compare
 * @return true if positions are equal, false otherwise
 */
bool Rules::positions_equal(const std::pair<int, int>& pos1, const std::pair<int, int>& pos2) const {
    return pos1.first == pos2.first && pos1.second == pos2.second;
}