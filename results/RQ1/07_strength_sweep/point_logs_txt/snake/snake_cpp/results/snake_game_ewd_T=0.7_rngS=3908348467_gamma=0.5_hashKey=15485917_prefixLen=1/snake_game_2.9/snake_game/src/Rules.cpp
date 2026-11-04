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
#include <utility>

/**
 * @brief Constructs a new Rules instance.
 * 
 * @param map The game map to enforce boundaries on
 */
Rules::Rules(const Map& map) : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @return bool True if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
    // Get the snake's head position
    Point head_position = snake.getPosition();
    
    // Check if head position is within map bounds
    if (!map_.isInBounds(std::make_pair(head_position.x, head_position.y))) {
        return true;
    }
    
    // In a more complex implementation, we would check for self-collision
    // For now, we assume no self-collision logic is implemented
    // This is a simplified version for the current scope
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake The snake to check
 * @param food The food to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Point snake_position = snake.getPosition();
    Point food_position = food.getPosition();
    
    // Check if snake head position matches food position
    return (snake_position.x == food_position.x && 
            snake_position.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method determines whether the game should continue or end
 * based on collision detection and food consumption.
 * 
 * @param snake The snake in the game
 * @param food The food item in the game
 * @param game_over Reference to a boolean indicating if the game is over
 * @return bool True if the game state was updated, false otherwise
 */
bool Rules::updateGameState(const Snake& snake, const Food& food, bool& game_over) const {
    // Check for collisions
    if (checkCollision(snake)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // In a more complete implementation, we would handle the food consumption
        // For now, we just return true to indicate state was updated
        return true;
    }
    
    // No state change
    return false;
}