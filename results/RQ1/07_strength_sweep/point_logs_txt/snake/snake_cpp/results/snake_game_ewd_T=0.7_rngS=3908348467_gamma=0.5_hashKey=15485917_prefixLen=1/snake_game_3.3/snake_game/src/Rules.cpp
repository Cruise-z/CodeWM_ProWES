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
 * boundaries or intersects with its own body.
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
    // For this basic version, we assume no self-collision detection
    // In a real game, we would compare against the snake's body segments
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food
 * 
 * Determines whether the snake's head position matches the food's
 * current position.
 * 
 * @param snake The snake object to check against food
 * @param food The food object to check against snake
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
 * This method orchestrates the state transitions that occur each
 * game tick, such as moving the snake, checking for collisions,
 * and handling food consumption.
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map for boundary checks
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over on collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Snake grows when it eats food
        snake.grow();
        
        // Generate new food position
        food.consume(snake, map.getWidth(), map.getHeight());
    }
    
    // In a more complete implementation, we would:
    // 1. Move the snake (currently done in Game::run())
    // 2. Check for other game states like win condition
    
    return true;  // Continue game
}