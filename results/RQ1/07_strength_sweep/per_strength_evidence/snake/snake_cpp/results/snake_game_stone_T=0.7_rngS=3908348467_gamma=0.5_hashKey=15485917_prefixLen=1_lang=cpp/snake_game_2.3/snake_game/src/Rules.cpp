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
Rules::Rules() {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake's head has collided with the map boundaries
 * or with any of its own body segments.
 * 
 * @param snake The snake object to check for collisions.
 * @param map The game map to check against.
 * @return bool True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head = snake.get_head();
    
    // Check if head is outside map boundaries
    if (!map.is_valid_position(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const auto& body = snake.get_body();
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
 * Determines if the snake's head is at the same position as the food.
 * 
 * @param snake The snake object to check.
 * @param food The food object to check against.
 * @return bool True if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    Point head = snake.get_head();
    Point food_pos = food.get_position();
    
    return head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Evaluates the current game situation and updates the state accordingly.
 * For example, if the snake collides, the game ends. If the snake grows
 * to a certain size, the player might win.
 * 
 * @param snake The current snake state.
 * @param food The current food state.
 * @param map The current map state.
 * @return GameState The updated game state.
 */
GameState Rules::update_game_state(const Snake& snake, const Food& food, const Map& map) const {
    // Check for collision first
    if (check_collision(snake, map)) {
        return GameState::GAME_OVER;
    }
    
    // Check if snake has reached winning length
    if (snake.get_length() >= kWinLength) {
        return GameState::WIN;
    }
    
    // If no special condition, game continues
    return GameState::RUNNING;
}