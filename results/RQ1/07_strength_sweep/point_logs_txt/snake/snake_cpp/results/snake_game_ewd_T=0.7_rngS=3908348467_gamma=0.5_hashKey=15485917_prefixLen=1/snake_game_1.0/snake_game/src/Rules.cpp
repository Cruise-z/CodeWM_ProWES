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
Rules::Rules() {
}

/**
 * @brief Checks if a position collides with game boundaries or snake body.
 * 
 * Determines whether a given position is invalid due to collision with
 * map boundaries or the snake's own body.
 * 
 * @param position The position to check for collision.
 * @param map The game map to check against.
 * @return true if collision occurs, false otherwise.
 */
bool Rules::check_collision(const Position& position, const Map& map) const {
    // Check boundary collision
    if (!map.is_valid_position(position)) {
        return true;
    }
    
    // Check self-collision (snake body)
    // Note: We don't check the head position since that's where the snake is moving
    // and it's expected to be at the new position after movement
    return false;  // Placeholder - actual implementation would check snake body
}

/**
 * @brief Checks if the snake has consumed food at its current position.
 * 
 * Determines whether the snake's head position matches the food position,
 * indicating food consumption.
 * 
 * @param snake_head The current head position of the snake.
 * @param food The food object to check against.
 * @return true if food is consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Position& snake_head, const Food& food) const {
    // Only check if food is active and positions match
    if (food.is_active() && snake_head == food.get_position()) {
        return true;
    }
    return false;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies game rules to update the state, such as growing the snake
 * when food is consumed or ending the game when collisions occur.
 * 
 * @param snake The snake whose state needs updating.
 * @param food The food object to potentially consume.
 * @param map The game map for boundary checks.
 * @return true if game should continue, false if game over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (check_collision(snake.get_head_position(), map)) {
        return false;  // Game over on collision
    }
    
    // Check for food consumption
    if (check_food_consumption(snake.get_head_position(), food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
    }
    
    // Game continues
    return true;
}