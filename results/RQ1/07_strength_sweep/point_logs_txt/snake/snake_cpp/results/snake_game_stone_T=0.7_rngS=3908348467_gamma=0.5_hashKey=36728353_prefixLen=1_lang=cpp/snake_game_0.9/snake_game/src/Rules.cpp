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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Default constructor for Rules.
 */
Rules::Rules() : game_running_(true) {}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * @param snake The snake to check for boundary collisions.
 * @param map The game map to check against.
 * @return True if the snake has collided with the map boundaries, false otherwise.
 */
bool Rules::checkBoundaryCollision(const Snake& snake, const Map& map) const {
    auto head_position = snake.getHeadPosition();
    return !map.isInBounds(head_position);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake The snake to check for self-collisions.
 * @return True if the snake has collided with itself, false otherwise.
 */
bool Rules::checkSelfCollision(const Snake& snake) const {
    return snake.checkSelfCollision();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check for food consumption.
 * @param food The food to check against.
 * @return True if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (!food.isPresent()) {
        return false;
    }
    
    auto snake_head = snake.getHeadPosition();
    auto food_position = food.getPosition();
    
    return snake_head == food_position;
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method should be called after each game tick to update the game state
 * according to the defined rules.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map for boundary checks.
 * @return True if the game should continue, false if the game is over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkBoundaryCollision(snake, map) || checkSelfCollision(snake)) {
        game_running_ = false;
        return false;
    }
    
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a random position
        // Note: In a full implementation, this would ensure the new food
        // doesn't appear on top of the snake
        // For now, we'll use a simple placeholder
        food.generate({5, 5}); // Simplified - in practice, this should be a random valid position
    }
    
    return game_running_;
}