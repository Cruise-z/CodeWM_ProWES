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
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : is_game_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * Determines whether the snake's head position is outside the map boundaries
 * or collides with any of its own body segments.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head = snake.GetPosition();
    
    // Check if the head is out of bounds
    if (!map.IsInBounds(head)) {
        return true;
    }
    
    // Check if the head collides with any body segment (excluding the head itself)
    // We start from index 1 since index 0 is the head
    const auto& segments = snake.GetSegments();
    for (size_t i = 1; i < segments.size(); ++i) {
        if (segments[i].x == head.x && segments[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food's position.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // If food is already consumed, return false
    if (food.IsConsumed()) {
        return false;
    }
    
    // Get the snake's head position
    Point head = snake.GetPosition();
    
    // Get the food's position
    Point food_pos = food.GetPosition();
    
    // Check if they match
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the game state transitions such as growing the snake
 * when food is consumed, or ending the game when a collision occurs.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map for boundary checks.
 * @return true if the game should continue, false if the game has ended.
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        is_game_running_ = false;
        return false;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate(snake, map);
    }
    
    return is_game_running_;
}