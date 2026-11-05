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

/**
 * @brief Checks if the snake has collided with the map boundaries
 * 
 * @param snake The snake to check for collisions
 * @param map The map to check against
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    Position snake_pos = snake.getPosition();
    
    // Check if snake is outside the map boundaries
    if (snake_pos.x < 0 || snake_pos.x >= map.getWidth() ||
        snake_pos.y < 0 || snake_pos.y >= map.getHeight()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food
 * 
 * @param snake The snake to check
 * @param food The food to check
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    Position snake_pos = snake.getPosition();
    Position food_pos = food.getPosition();
    
    // Check if snake head position matches food position
    return (snake_pos.x == food_pos.x && snake_pos.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions
 * 
 * This method determines if the game should continue or end based on
 * collision and food consumption states.
 * 
 * @param snake The snake in the game
 * @param food The food in the game
 * @param map The map in the game
 * @return true if the game should continue, false if game over
 */
bool Rules::updateGameState(const Snake& snake, const Food& food, const Map& map) const {
    // Check for collisions with walls
    if (checkCollision(snake, map)) {
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        return true; // Game continues after eating food
    }
    
    // If no collision and no food consumption, game continues
    return true;
}