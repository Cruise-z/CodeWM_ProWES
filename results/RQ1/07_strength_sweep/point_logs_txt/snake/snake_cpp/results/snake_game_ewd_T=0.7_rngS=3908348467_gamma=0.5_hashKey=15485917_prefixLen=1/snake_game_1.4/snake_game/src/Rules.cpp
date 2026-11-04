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
 * This allows the rules to check boundaries and other map-related constraints.
 * 
 * @param map The game map that defines the playable area
 */
Rules::Rules(const Map& map) : map_(map) {
}

/**
 * @brief Checks if the snake has collided with anything.
 * 
 * Determines if the snake's head has collided with the map boundaries
 * or with any part of the snake's own body.
 * 
 * @param snake The snake to check for collisions
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake) const {
    // Get snake head position
    Snake::Position head = snake.getPosition();
    
    // Check collision with map boundaries
    if (head.first < 0 || head.first >= map_.getWidth() ||
        head.second < 0 || head.second >= map_.getHeight()) {
        return true;
    }
    
    // Check collision with self (head collides with any body segment)
    // We skip the first element since it's the head itself
    for (size_t i = 1; i < snake.getLength(); ++i) {
        if (snake.getPosition() == snake.getBodySegment(i)) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines if the snake's head is currently at the same position
 * as the food item.
 * 
 * @param snake The snake to check
 * @param food The food item to check against
 * @return bool True if the snake has consumed the food, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    return snake.getPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the game state transitions, such as:
 * - Growing the snake when food is consumed
 * - Ending the game when a collision occurs
 * 
 * @param snake The snake whose state might change
 * @param food The food item that might be consumed
 * @param game_over Reference to a boolean indicating if the game is over
 * @return bool True if the game state was updated, false otherwise
 */
bool Rules::updateGameState(Snake& snake, Food& food, bool& game_over) const {
    bool updated = false;
    
    // Check for collision and end game if needed
    if (checkCollision(snake)) {
        game_over = true;
        updated = true;
    }
    
    // Check for food consumption and handle accordingly
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        updated = true;
    }
    
    return updated;
}

/**
 * @brief Gets a reference to the game map.
 * 
 * @return const Map& Reference to the game map
 */
const Map& Rules::getMap() const {
    return map_;
}