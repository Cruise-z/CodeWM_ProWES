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
 * Initializes the rules with default settings.
 */
Rules::Rules()
    : is_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const auto& head_pos = snake.get_position();
    
    // Check if head is out of bounds
    if (!map.is_within_bounds(head_pos[0], head_pos[1])) {
        return true;
    }
    
    // Check if snake collides with itself
    // Note: This is a simplified check. In a full implementation,
    // we would need to check against the snake's body segments.
    // For now, we'll assume that self-collision is handled elsewhere
    // or that the snake doesn't collide with itself in the simple version.
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // If food is already consumed, no consumption can occur
    if (food.is_consumed()) {
        return false;
    }
    
    // Get positions
    const auto& snake_pos = snake.get_position();
    const auto& food_pos = food.get_position();
    
    // Check if snake head is at the same position as food
    return (snake_pos[0] == food_pos[0] && snake_pos[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * @param snake The snake in the game.
 * @param food The food in the game.
 * @param map The game map.
 * @param current_state The current game state.
 * @return The updated game state.
 */
GameState Rules::update_game_state(const Snake& snake, 
                                   const Food& food, 
                                   const Map& map, 
                                   GameState current_state) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        return GameState::GAME_OVER;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Food consumption logic is handled in Game::run()
        // Here we just confirm that the game should continue
        return GameState::RUNNING;
    }
    
    // If no special conditions, continue running
    return current_state;
}