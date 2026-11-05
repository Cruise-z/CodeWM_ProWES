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
 * @brief Checks if the snake has collided with the map boundaries
 * @param snake The snake to check
 * @param map The game map
 * @return True if collision with boundaries occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    Position head_pos = snake.getPosition();
    
    // Check if snake head is outside the map boundaries
    if (head_pos.x < 0 || head_pos.x >= map.getWidth() ||
        head_pos.y < 0 || head_pos.y >= map.getHeight()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food
 * @param snake The snake to check
 * @param food The food item to check
 * @return True if snake head position matches food position, false otherwise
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
 * @brief Checks if the snake has collided with itself
 * @param snake The snake to check
 * @return True if self-collision occurred, false otherwise
 */
bool Rules::checkSelfCollision(const Snake& snake) const {
    // In a simplified implementation, we assume no self-collision
    // In a full implementation, we would track the snake's body segments
    // and check if the head collides with any body segment
    return false;
}

/**
 * @brief Updates the game state based on current conditions
 * @param snake The snake in the game
 * @param food The food item in the game
 * @param map The game map
 * @return True if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions with walls
    if (checkCollision(snake, map)) {
        return false; // Game over on wall collision
    }
    
    // Check for self-collision
    if (checkSelfCollision(snake)) {
        return false; // Game over on self-collision
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a random position
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // Check for win condition (optional)
    if (snake.getLength() >= kMaxSnakeLength) {
        return false; // Game over on reaching maximum length
    }
    
    return true; // Continue game
}