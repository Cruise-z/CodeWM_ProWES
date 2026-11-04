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
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake to check for collisions.
 * @param map The game map to check against.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is outside map boundaries
    if (!map.IsInside(snake.GetPosition())) {
        return true;
    }
    
    // Check if snake collides with itself
    return CheckSelfCollision(snake);
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check.
 * @param food The food to check against.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.IsConsumed()) {
        return false;
    }
    
    const auto& snake_head = snake.GetPosition();
    const auto& food_pos = food.GetPosition();
    
    // Check if snake head position matches food position
    return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * after consuming food and updating game over conditions.
 * 
 * @param snake The snake whose state needs to be updated.
 * @param food The food whose state needs to be updated.
 * @param map The game map (used for boundary checks).
 * @param game_over Reference to the game over flag to be updated.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return;
    }
    
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
    }
}

/**
 * @brief Checks if the snake's head collides with any part of its body.
 * 
 * @param snake The snake to check.
 * @return true if collision with self occurs, false otherwise.
 */
bool Rules::CheckSelfCollision(const Snake& snake) const {
    const auto& head = snake.GetPosition();
    
    // Skip the head (first element) as it's always at the head position
    const auto& body = snake.GetBody(); // This method needs to be added to Snake class
    
    // Iterate through the body segments (excluding head)
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i][0] == head[0] && body[i][1] == head[1]) {
            return true;
        }
    }
    
    return false;
}