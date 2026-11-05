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
 * Initializes the rules engine with default settings and configurations.
 */
Rules::Rules() {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines whether the snake's head position is invalid,
 * either because it has hit the map boundaries or has collided with
 * its own body.
 * 
 * @param snake The snake entity to check for collisions
 * @param map The game map to check against boundaries
 * @return true if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is within map boundaries
    if (!map.isWithinBounds(snake.getHeadPosition())) {
        return true;
    }
    
    // Check if snake head collides with its own body
    const auto& body = snake.getBody();
    const auto head_position = snake.getHeadPosition();
    
    // Start from index 1 to skip the head itself
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head is at the same position as the food,
 * indicating that the food has been consumed.
 * 
 * @param snake The snake entity to check
 * @param food The food item to check against
 * @return true if the food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return snake.getHeadPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for updating the game state after each
 * game tick. It checks for collisions, food consumption, and triggers
 * appropriate actions such as growing the snake or ending the game.
 * 
 * @param snake The snake entity to update
 * @param food The food item to update
 * @param map The game map to check against
 * @return true if the game should continue, false if the game is over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return GAME_OVER;
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate();
    }
    
    return CONTINUE_GAME;
}