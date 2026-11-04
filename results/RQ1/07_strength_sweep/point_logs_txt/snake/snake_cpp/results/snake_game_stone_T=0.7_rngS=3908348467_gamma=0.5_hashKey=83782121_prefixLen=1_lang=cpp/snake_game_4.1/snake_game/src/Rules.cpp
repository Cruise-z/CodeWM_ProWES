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
 * @brief Construct a new Rules object
 */
Rules::Rules() = default;

/**
 * @brief Destroy the Rules object
 */
Rules::~Rules() = default;

/**
 * @brief Check if snake collides with boundaries or itself
 * 
 * @param snake the snake to check
 * @param map the game map
 * @return true if collision occurs
 * @return false if no collision
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    int snake_x = snake.getX();
    int snake_y = snake.getY();
    
    // Check if snake is out of bounds
    if (!map.isInBounds(snake_x, snake_y)) {
        return true;
    }
    
    // For simplicity in this basic implementation,
    // we assume collision with self is handled by game state
    // In a full implementation, this would check snake body segments
    return false;
}

/**
 * @brief Check if snake has consumed food
 * 
 * @param snake the snake to check
 * @param food the food to check
 * @return true if snake head is at same position as food
 * @return false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isActive()) {
        return false;
    }
    
    return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

/**
 * @brief Update game state based on current conditions
 * 
 * @param snake reference to the snake object
 * @param food reference to the food object
 * @param map reference to the map object
 * @return true if game should continue
 * @return false if game should end
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game ends on collision
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food at random position
        // For simplicity, placing at a fixed position
        food.generate(15, 15);
    }
    
    // Game continues
    return true;
}