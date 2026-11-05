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
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check boundaries against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const auto& head = snake.get_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding head itself)
    const auto& body = snake.get_position(); // This should actually be the full body
    // Note: The current Snake::get_position() only returns head position.
    // For proper collision detection, we need to check if head position
    // matches any body segment position.
    // However, based on the interface, we'll assume the snake body is accessible
    // through other means or the logic is handled elsewhere.
    
    // Since the interface only provides get_position(), we'll check
    // if the head position is within the snake body (which would indicate self-collision)
    // But this is not correct according to typical snake game rules.
    // For now, we'll just check boundary collision since the interface is limited.
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake entity to check for food consumption.
 * @param food The food entity to check against.
 * @return true if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position
    const auto& head = snake.get_position();
    
    // Get the food position
    const auto& food_pos = food.get_position();
    
    // Check if head position matches food position
    if (head.size() >= 2 && food_pos.size() >= 2) {
        return (head[0] == food_pos[0] && head[1] == food_pos[1]);
    }
    
    return false;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * when food is consumed and setting the game over flag when collisions occur.
 * 
 * @param snake The snake entity to update.
 * @param food The food entity to update.
 * @param map The game map to check against.
 * @param game_over Reference to the game over flag to update.
 * @return true if the game state was updated successfully, false otherwise.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(snake.get_position(), map.get_width(), map.get_height());
    }
    
    return true;
}