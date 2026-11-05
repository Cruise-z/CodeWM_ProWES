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
 * Initializes the rules engine with a reference to the game map.
 * 
 * @param map Reference to the game map to enforce boundaries
 */
Rules::Rules(const Map& map) : map_(map) {}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head position is invalid due to
 * collision with its own body or the map edges.
 * 
 * @param snake Reference to the snake object to check
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
    // Get the snake's head position
    const auto& head = snake.getPosition();
    
    // Check if head is outside the map boundaries
    if (!map_.isValidPosition(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const auto& body = snake.getBody();  // This method needs to be added to Snake class
    
    // Iterate through body segments to check for collision
    for (size_t i = 0; i < body.size(); ++i) {
        if (body[i] == head) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is at the same position as the food.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is active and snake head is at the same position as food
    if (!food.isActive()) {
        return false;
    }
    
    const auto& head = snake.getPosition();
    const auto& food_pos = food.getPosition();
    
    return head == food_pos;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the consequences of game events such as
 * food consumption (snake growth) and collisions (game over).
 * 
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @param is_game_over Reference to a boolean flag indicating game status
 */
void Rules::updateGameState(Snake& snake, Food& food, bool& is_game_over) const {
    // Check for collision first
    if (checkCollision(snake)) {
        is_game_over = true;
        return;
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
}