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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : score_(kDefaultScore_) {}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * Determines whether the snake's head position is outside the valid
 * playing area defined by the map boundaries.
 * 
 * @param snake Reference to the Snake object to check
 * @param map Reference to the Map object defining boundaries
 * @return true if the snake has collided with map boundaries
 * @return false otherwise
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    auto head_pos = snake.get_head_position();
    return !map.is_within_bounds(head_pos.first, head_pos.second);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * Determines whether the snake's head has occupied the same position
 * as any of its body segments.
 * 
 * @param snake Reference to the Snake object to check
 * @return true if the snake has collided with itself
 * @return false otherwise
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.check_self_collision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head is currently occupying the same
 * position as the food item.
 * 
 * @param snake Reference to the Snake object to check
 * @param food Reference to the Food object to check against
 * @return true if the snake has consumed the food
 * @return false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    auto head_pos = snake.get_head_position();
    auto food_pos = food.get_position();
    
    return (head_pos.first == food_pos.first && head_pos.second == food_pos.second);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies all necessary state changes including:
 * - Handling food consumption (growing snake, generating new food)
 * - Checking for collisions (game over conditions)
 * 
 * @param snake Reference to the Snake object to update
 * @param food Reference to the Food object to update
 * @param map Reference to the Map object for boundary checks
 * @return true if the game should continue
 * @return false if the game has ended
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (check_boundary_collision(snake, map)) {
        return false;
    }
    
    // Check for self collision
    if (check_self_collision(snake)) {
        return false;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
        
        // Increment score
        score_++;
    }
    
    return true;
}