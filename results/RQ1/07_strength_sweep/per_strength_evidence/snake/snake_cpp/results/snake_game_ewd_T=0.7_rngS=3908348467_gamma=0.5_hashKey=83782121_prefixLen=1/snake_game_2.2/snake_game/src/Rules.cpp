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

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rule engine with default settings.
 */
Rules::Rules() : game_state_(GameState::RUNNING) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position intersects with
 * any part of its body or goes outside the map boundaries.
 * 
 * @param snake Reference to the snake entity
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.get_position();
    
    // Check if head is outside map boundaries
    if (!map.is_within_bounds(head_position)) {
        return true;
    }
    
    // Check if head collides with any body segment
    auto body = snake.get_body();  // Assuming Snake has get_body() method
    for (size_t i = 0; i < body.size(); ++i) {
        if (body[i] == head_position) {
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
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    auto snake_head = snake.get_position();
    auto food_position = food.get_position();
    
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method evaluates whether the game should continue running
 * or transition to a game over state.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @param map Reference to the game map
 * @return GameState Updated game state
 */
Rules::GameState Rules::update_game_state(const Snake& snake, const Food& food, const Map& map) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        return GameState::GAME_OVER;
    }
    
    // Game continues running
    return GameState::RUNNING;
}