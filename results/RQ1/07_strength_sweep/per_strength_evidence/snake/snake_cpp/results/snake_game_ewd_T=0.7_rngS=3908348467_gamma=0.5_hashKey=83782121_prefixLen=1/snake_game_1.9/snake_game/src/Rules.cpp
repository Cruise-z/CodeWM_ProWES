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
 * @brief Constructs a new Rules instance with default settings.
 * 
 * Initializes the rules engine with default parameters for game logic.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines whether the snake has collided with the map boundaries
 * or with its own body segments.
 * 
 * @param snake The snake entity to check for collisions
 * @param map The game map containing boundaries
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    auto head_pos = snake.get_head_position();
    if (!map.is_within_bounds(head_pos.first, head_pos.second)) {
        return true;
    }
    
    // Check self-collision
    auto body = snake.get_body();  // This method needs to be added to Snake class
    auto head = body.front();
    
    // Compare head position with all body segments except the head itself
    for (size_t i = 1; i < body.size(); ++i) {
        if (head == body[i]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head is currently occupying the same
 * position as the food item.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return true if food has been consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (food.is_consumed()) {
        return false;
    }
    
    auto snake_head = snake.get_head_position();
    auto food_pos = food.get_position();
    
    return (snake_head == food_pos);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as growing the snake
 * when food is consumed or ending the game when a collision occurs.
 * 
 * @param snake The snake entity whose state may change
 * @param food The food item that may be consumed
 * @param map The game map for boundary checks
 * @param game_over Reference to a boolean flag indicating game over state
 * @return true if the game state was updated, false otherwise
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    bool state_changed = false;
    
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over = true;
        state_changed = true;
        return state_changed;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.get_width(), map.get_height());
        
        state_changed = true;
    }
    
    return state_changed;
}