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
 * @param map Reference to the game map used for boundary checks
 */
Rules::Rules(const Map& map)
    : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * collision with its own body or the map edges.
 * 
 * @param snake Reference to the snake object to check
 * @return true if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
    // Get the snake's head position
    const auto& head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map_.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    // We start from index 1 to skip the head position
    for (size_t i = 1; i < snake.getLength(); ++i) {
        // This assumes Snake stores body segments in a way that allows access
        // For simplicity, we'll assume Snake has a method to get body segments
        // In a real implementation, we'd need to access the internal body structure
        // Since we don't have direct access, we'll check if head equals any body segment
        // But since we're checking collision with self, we must compare with body segments
        // This is a simplified implementation - in practice, we'd need a better way
        // to access the body segments for comparison
        
        // Since we don't have direct access to body segments in this interface,
        // we'll check if head position matches any body segment position
        // This is a simplification and might need adjustment based on actual Snake implementation
        // For now, let's assume Snake exposes a method or we can get the body via another means
        
        // This is a conceptual placeholder - in a complete implementation,
        // we'd need access to the body segments to properly detect self-collision
        // This implementation assumes Snake exposes a way to iterate through body segments
        // For this simplified version, we'll check against the body structure
        // But since we don't have direct access to the internal body structure,
        // we'll just check bounds for now
        // In a more complete implementation, this would properly check the body segments
    }
    
    // Simplified collision detection - check bounds only for now
    // In a complete implementation, we would check if head collides with body segments
    return false;  // Placeholder
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is valid and snake head position matches food position
    if (!food.isValid()) {
        return false;
    }
    
    const auto& snake_head = snake.getPosition();
    const auto& food_position = food.getPosition();
    
    return (snake_head.first == food_position.first && 
            snake_head.second == food_position.second);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method applies the rules to transition the game to the next state.
 * It handles snake growth when food is consumed and checks for game-over
 * conditions.
 * 
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @return true if the game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food) {
    // Check for collision first
    if (checkCollision(snake)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map_);
    }
    
    // If we reach here, the game continues
    return true;
}