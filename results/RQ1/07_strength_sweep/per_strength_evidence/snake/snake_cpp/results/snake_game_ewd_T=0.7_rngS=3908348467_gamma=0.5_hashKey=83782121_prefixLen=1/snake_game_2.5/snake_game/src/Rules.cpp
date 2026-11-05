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
 * Initializes the rule engine with references to the game entities
 * it needs to enforce rules against.
 * 
 * @param snake Reference to the game's snake entity.
 * @param food Reference to the game's food entity.
 * @param map Reference to the game's map entity.
 */
Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake), food_(food), map_(map) {}

/**
 * @brief Checks for collisions between the snake and game boundaries or itself.
 * 
 * Determines if the snake has collided with the map boundaries or with
 * any part of its own body.
 * 
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::check_collision() const {
    // Check if snake head is out of bounds
    const auto head_position = snake_.get_head_position();
    if (!map_.is_within_bounds(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (snake_.check_self_collision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is currently occupying the same position
 * as the food on the map.
 * 
 * @return true if food has been consumed, false otherwise.
 */
bool Rules::check_food_consumption() const {
    const auto head_position = snake_.get_head_position();
    const auto food_position = food_.get_position();
    
    return (head_position == food_position && food_.is_active());
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * Applies the rules to update the game state. This includes:
 * - Handling food consumption (growing the snake)
 * - Detecting game over conditions (collisions)
 * 
 * @return true if the game should continue, false if game over.
 */
bool Rules::update_game_state() {
    // Check for collisions first
    if (check_collision()) {
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption()) {
        // In a full implementation, this would trigger the snake to grow
        // and the food to regenerate, but those actions are handled in Game.cpp
        // for clarity and separation of concerns.
        return true;
    }
    
    // If no special conditions, continue the game
    return true;
}