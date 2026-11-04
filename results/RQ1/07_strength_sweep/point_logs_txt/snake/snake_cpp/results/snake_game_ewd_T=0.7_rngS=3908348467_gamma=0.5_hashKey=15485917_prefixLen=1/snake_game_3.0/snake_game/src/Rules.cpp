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
 * @brief Checks if the snake has collided with the map boundaries or itself
 * @param snake The snake to check for collisions
 * @param map The game map
 * @return true if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    Position head_pos = snake.getPosition();
    if (head_pos.x < 0 || head_pos.x >= map.getWidth() ||
        head_pos.y < 0 || head_pos.y >= map.getHeight()) {
        return true;
    }
    
    // Check self collision
    return checkSelfCollision(snake);
}

/**
 * @brief Checks if the snake has consumed food
 * @param snake The snake to check
 * @param food The food item to check against
 * @return true if the snake's head position matches the food position, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    Position snake_head = snake.getPosition();
    Position food_pos = food.getPosition();
    
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on the current conditions
 * @param snake The snake whose state needs to be updated
 * @param food The food item whose state needs to be updated
 * @param map The game map
 * @return true if the game should continue, false if the game is over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over on collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a random position
        food.generate(map.getWidth(), map.getHeight());
    }
    
    return true;  // Game continues
}

/**
 * @brief Checks if the snake collides with itself
 * @param snake The snake to check
 * @return true if collision with self occurs, false otherwise
 */
bool Rules::checkSelfCollision(const Snake& snake) const {
    // In a simplified implementation, we don't track the full snake body
    // For now, we assume no self-collision detection is implemented here
    // In a more complete implementation, this would compare the head position 
    // against all other segments of the snake's body
    return false;  // Simplified - no self-collision detection in this version
}