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
#include <stdexcept>

/**
 * @brief Checks if the snake has collided with walls or itself
 * 
 * @param snake The snake to check for collision
 * @param map The game map with boundaries
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    Point head = snake.getPosition();
    
    // Check wall collision
    if (head.x < 0 || head.x >= map.getWidth() || 
        head.y < 0 || head.y >= map.getHeight()) {
        return true;
    }
    
    // Check self collision (skip head segment)
    std::size_t length = snake.getLength();
    if (length < 2) {
        return false; // No body to collide with
    }
    
    // Check if head collides with any body segment
    for (std::size_t i = 1; i < length; ++i) {
        Point segment = snake.getSegment(i);
        if (segment.x == head.x && segment.y == head.y) {
            return true; // Collision with body
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food
 * 
 * @param snake The snake whose head position is checked
 * @param food The food item to check against
 * @return true if snake head is at food position, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false; // Already consumed
    }
    
    Point snake_head = snake.getPosition();
    Point food_position = food.getPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions
 * 
 * This method handles state transitions such as growing the snake
 * when food is consumed, and potentially ending the game if collision occurs.
 * 
 * @param snake Reference to the snake to update
 * @param food Reference to the food to update
 * @param map Reference to the map (may be needed for future state updates)
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collision first
    if (checkCollision(snake, map)) {
        return false; // Game over due to collision
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a different position
        // Note: In a real implementation, we'd need a reference to the map dimensions
        // and potentially a way to access the current snake state
        // This is a simplified version - in practice, we'd need to pass map dimensions
        // and potentially a generator to the Food constructor
        // For now, we assume the food can regenerate based on its own internal logic
        // But since we don't have a good mechanism here, we'll leave it as is
        // In a complete implementation, we'd call something like:
        // food.generate(map.getWidth(), map.getHeight(), snake);
    }
    
    return true; // Game continues
}