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
Rules::Rules() : is_running_(true) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid,
 * either because it has hit the map boundaries or has collided with
 * its own body.
 * 
 * @param snake The snake entity to check
 * @param map The game map for boundary checking
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head = snake.getPosition();
    
    // Check if head is out of map bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with any body segment
    // Start from index 1 to skip the head itself
    for (size_t i = 1; i < snake.getLength(); ++i) {
        if (snake.getPosition() == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position,
 * indicating food consumption.
 * 
 * @param snake The snake entity
 * @param food The food item
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Point snake_head = snake.getPosition();
    Point food_position = food.getPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the results of collision and food consumption checks
 * to update the game state accordingly. It may trigger snake growth or
 * game over conditions.
 * 
 * @param snake The snake entity to update
 * @param food The food item to potentially consume
 * @param map The game map for boundary checking
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate();
    }
    
    return is_running_;
}