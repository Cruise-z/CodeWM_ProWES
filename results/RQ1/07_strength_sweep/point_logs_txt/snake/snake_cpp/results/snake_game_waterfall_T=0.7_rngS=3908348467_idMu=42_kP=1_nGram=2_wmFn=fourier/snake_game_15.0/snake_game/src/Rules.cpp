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
 * @brief Checks if the snake has collided with the boundaries or itself.
 * 
 * @param snake The current snake instance
 * @param map The game map with boundaries
 * @return True if collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get the snake head position
    const Point& head = snake.GetHead();
    
    // Check if head is outside the map boundaries
    if (!map.IsInside(head)) {
        return true;
    }
    
    // Check if snake head collides with its own body
    const auto& body = snake.GetBody();
    // Start from index 1 to skip the head
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The current snake instance
 * @param food The current food instance
 * @return True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Only check if food is not consumed yet
    if (food.IsConsumed()) {
        return false;
    }
    
    const Point& snake_head = snake.GetHead();
    const Point& food_pos = food.GetPosition();
    
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * @param snake The current snake instance
 * @param food The current food instance
 * @param map The game map with boundaries
 * @param score Reference to score variable to update
 * @param game_over Reference to game over flag to update
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map, 
                           std::int32_t& score, bool& game_over) const {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        game_over = true;
        return;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Increase score
        score += 1;
        
        // Make snake grow
        snake.Grow();
        
        // Consume the food
        food.Consume();
    }
}