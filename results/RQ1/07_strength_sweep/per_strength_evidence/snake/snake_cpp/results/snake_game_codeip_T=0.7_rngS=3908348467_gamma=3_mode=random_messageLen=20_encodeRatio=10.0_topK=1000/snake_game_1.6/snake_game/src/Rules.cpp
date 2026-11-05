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
 * @brief Construct a new Rules object.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {}

/**
 * @brief Check if the snake has collided with boundaries or itself.
 * 
 * Determines whether the snake's current position is invalid due to
 * hitting the map boundaries or colliding with its own body.
 * 
 * @param snake Reference to the snake entity.
 * @param map Reference to the game map.
 * @return true if a collision occurred.
 * @return false if no collision occurred.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake's head is outside the map boundaries
    if (!map.isValidPosition(snake.getX(), snake.getY())) {
        return true;
    }
    
    // In a more complete implementation, we would also check for self-collision
    // For now, we assume self-collision is handled elsewhere or not implemented
    
    return false;
}

/**
 * @brief Check if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return true if food was consumed.
 * @return false if no food was consumed.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is active and snake's head position matches food position
    if (food.isActive() && 
        snake.getX() == food.getX() && 
        snake.getY() == food.getY()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Update the game state based on current conditions.
 * 
 * Applies all necessary state transitions such as growing the snake
 * when food is consumed, or ending the game when a collision occurs.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 * @return true if the game should continue.
 * @return false if the game has ended.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false; // Game ends on collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a random valid position
        // For simplicity, we'll place it at a fixed position
        // In a real implementation, this would be random
        food.generate(8, 8);
    }
    
    // Move the snake
    snake.move();
    
    // Game continues
    return true;
}