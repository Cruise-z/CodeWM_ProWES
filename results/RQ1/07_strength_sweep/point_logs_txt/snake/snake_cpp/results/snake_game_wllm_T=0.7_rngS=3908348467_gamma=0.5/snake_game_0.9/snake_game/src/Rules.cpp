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
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * A collision occurs if the snake's head position is outside the map boundaries
 * or if the head position overlaps with any part of the snake's body.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return bool True if a collision occurred, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check boundary collision first
    if (CheckBoundaryCollision(snake, map)) {
        return true;
    }
    
    // Check self collision
    if (CheckSelfCollision(snake)) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * A food consumption occurs if the snake's head position matches the food's position
 * and the food is currently available.
 * 
 * @param snake The snake to check for food consumption
 * @param food The food to check against
 * @return bool True if food was consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is available
    if (!food.IsAvailable()) {
        return false;
    }
    
    // Check if snake head position matches food position
    Point snake_head = snake.GetPosition();
    Point food_position = food.GetPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the necessary state transitions, such as making the snake
 * grow when food is consumed and generating new food when needed.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food whose state needs updating
 * @param map The game map to use for validation
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check if food was consumed
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume();
        
        // Generate new food
        food.Generate(map, snake);
    }
}

/**
 * @brief Checks if the snake's head collides with its own body.
 * 
 * @param snake The snake to check
 * @return bool True if head collides with body, false otherwise
 */
bool Rules::CheckSelfCollision(const Snake& snake) const {
    Point head = snake.GetPosition();
    
    // Start from index 1 since index 0 is the head
    for (size_t i = 1; i < snake.GetLength(); ++i) {
        Point segment = snake.GetBody()[i];
        if (head.x == segment.x && head.y == segment.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake's head is within map boundaries.
 * 
 * @param snake The snake to check
 * @param map The map to check against
 * @return bool True if head is within boundaries, false otherwise
 */
bool Rules::CheckBoundaryCollision(const Snake& snake, const Map& map) const {
    Point head = snake.GetPosition();
    return !map.IsValidPosition(head);
}