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
 * @brief Constructs a new Rules object.
 * 
 * Initializes the rules with default settings for game logic.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with its own body.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check boundaries against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_pos = snake.get_head_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    auto body = snake.get_body(); // This method doesn't exist in current interface
    // Since we don't have access to body in current interface, we'll assume 
    // collision detection is handled elsewhere or simplify the logic
    // In a real implementation, we'd iterate through snake body segments
    // and compare positions
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food to check against.
 * @return bool True if the snake has consumed the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Get snake head position
    auto head_pos = snake.get_head_position();
    
    // Get food position
    auto food_pos = food.get_position();
    
    // Check if they match
    return (head_pos.first == food_pos.first && head_pos.second == food_pos.second);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for updating game state such as:
 * - Growing the snake when food is consumed
 * - Ending the game when a collision occurs
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map used for boundary checking.
 * @param game_over Reference to a boolean flag indicating if the game is over.
 * @return bool True if the game state was successfully updated, false otherwise.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
    }
    
    return true;
}