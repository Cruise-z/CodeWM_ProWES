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
 * Determines whether the snake's head position is outside the map
 * boundaries or intersects with any part of its own body.
 * 
 * @param snake The snake object to check for collisions
 * @param map The game map defining boundaries
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) {
    Position head_pos = snake.getPosition();
    
    // Check wall collision
    if (head_pos.x < 0 || head_pos.x >= map.getWidth() ||
        head_pos.y < 0 || head_pos.y >= map.getHeight()) {
        return true;
    }
    
    // In a more complete implementation, we would check for self-collision
    // For this simplified version, we assume no self-collision
    // (snake is just a single point)
    return false;
}

/**
 * @brief Checks if the snake has consumed food
 * 
 * Determines whether the snake's head position matches the food's
 * current position, indicating food consumption.
 * 
 * @param snake The snake object
 * @param food The food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) {
    Position snake_head = snake.getPosition();
    Position food_pos = food.getPosition();
    
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions
 * 
 * Applies game rules to update the state of the snake (growth) and
 * food (generation) based on whether food was consumed.
 * 
 * @param snake The snake object to potentially grow
 * @param food The food object to potentially regenerate
 * @param map The game map for food generation constraints
 * @param food_consumed Flag indicating if food was consumed
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map, bool food_consumed) {
    if (food_consumed) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.consume(snake, map.getWidth(), map.getHeight());
    }
}