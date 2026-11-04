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
#include <iostream>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() : is_game_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * Determines whether the snake's head has collided with any of its body segments.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to consider for boundary checks.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // First check if snake head is within map bounds
    if (!map.is_within_bounds(snake.get_head())) {
        return true;
    }
    
    // Check if snake head collides with any body segment (excluding the head itself)
    const auto& body = snake.get_body();
    const auto& head = snake.get_head();
    
    // Start from index 1 to skip the head segment
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head is at the same position as the food.
 * 
 * @param snake The snake to check.
 * @param food The food item to check against.
 * @return True if food was consumed, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    return snake.get_head() == food.get_position();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method orchestrates the application of game rules, including
 * handling food consumption, snake growth, and detecting game-over conditions.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food item whose state needs to be updated.
 * @param map The game map to consider for boundary checks.
 * @return True if the game should continue, false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions (self-collision or boundary collision)
    if (check_collision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the current food
        food.consume();
        
        // Generate new food at a different position
        food.generate(snake.get_body(), map.get_width(), map.get_height());
    }
    
    // Move the snake forward
    snake.move();
    
    return is_game_running_;
}