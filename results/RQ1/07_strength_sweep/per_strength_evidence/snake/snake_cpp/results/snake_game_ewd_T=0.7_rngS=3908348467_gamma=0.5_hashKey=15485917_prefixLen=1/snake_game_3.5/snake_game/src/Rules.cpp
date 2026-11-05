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
 * @brief Checks if the snake has collided with walls or itself
 * 
 * Determines if the snake's head position is outside the map boundaries
 * or if it has collided with its own body.
 * 
 * @param snake The snake object to check for collisions
 * @param map The game map defining boundaries
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) {
    const Position& head_pos = snake.getPosition();
    
    // Check boundary collision
    if (!isPositionWithinBounds(head_pos, map)) {
        return true;
    }
    
    // Check self collision (simplified - in a full implementation,
    // we would track the snake's body segments)
    return checkSelfCollision(snake);
}

/**
 * @brief Checks if the snake has consumed food
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) {
    if (!food.isActive()) {
        return false;
    }
    
    const Position& snake_head = snake.getPosition();
    const Position& food_pos = food.getPosition();
    
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions
 * 
 * This method orchestrates the state transitions in the game by:
 * - Checking for collisions
 * - Checking for food consumption
 * - Handling snake growth when food is consumed
 * - Handling food regeneration when consumed
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map for boundary checks
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false; // Game over on collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a valid position
        // Note: In a more complete implementation, we'd avoid placing food
        // on top of the snake's body. For simplicity, we'll just generate
        // a new random position here.
        food.generate(snake, map.getWidth(), map.getHeight());
    }
    
    return true; // Continue game
}

/**
 * @brief Checks if a position is within map boundaries
 * 
 * @param position The position to check
 * @param map The map to check against
 * @return true if position is within bounds, false otherwise
 */
bool Rules::isPositionWithinBounds(const Position& position, const Map& map) {
    return (position.x >= 0 && position.x < map.getWidth() &&
            position.y >= 0 && position.y < map.getHeight());
}

/**
 * @brief Checks if snake collides with its own body
 * 
 * @param snake The snake to check
 * @return true if collision with self occurs, false otherwise
 */
bool Rules::checkSelfCollision(const Snake& snake) {
    // Simplified implementation for now
    // In a complete implementation, we would compare the snake's head position
    // with all its body segments' positions
    return false; // Placeholder - actual self-collision detection would go here
}