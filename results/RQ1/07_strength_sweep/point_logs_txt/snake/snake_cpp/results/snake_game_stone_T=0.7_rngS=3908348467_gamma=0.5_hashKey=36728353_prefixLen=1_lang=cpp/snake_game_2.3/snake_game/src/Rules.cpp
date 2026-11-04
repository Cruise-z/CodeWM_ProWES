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
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * collision with its own body or the map edges.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return true if a collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.get_position();
    
    // Check if head is outside map boundaries
    if (!map.is_inside(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const auto body = snake.get_body();
    // Start from index 1 to skip the head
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
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Check if food has been consumed already
    if (food.is_consumed()) {
        return false;
    }
    
    // Check if snake head position matches food position
    return snake.get_position() == food.get_position();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies all game rules to transition from the current
 * game state to the next state. It checks for collisions, food consumption,
 * and updates the snake and food accordingly.
 * 
 * @param snake The snake in the current game state
 * @param food The food in the current game state
 * @param map The game map in the current game state
 * @return The updated game state
 */
GameState Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        is_running_ = false;
        return GameState::GAME_OVER;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map, snake);
    }
    
    return GameState::RUNNING;
}