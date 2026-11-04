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
Rules::Rules() : is_game_over_(false) {}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * @param snake Reference to the snake object
 * @param map Reference to the game map
 * @return true if collision detected, false otherwise
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of map boundaries
    Point head = snake.GetHead();
    return map.IsCollision(head);
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food consumed, false otherwise
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    Point head = snake.GetHead();
    Point food_pos = food.GetPosition();
    
    // Check if snake head is at the same position as food
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * after consuming food and checking for game over conditions.
 * 
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @param map Reference to the game map
 * @return true if game should continue, false if game over
 */
bool Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (CheckCollision(snake, map)) {
        is_game_over_ = true;
        return false;
    }
    
    // Check for food consumption
    if (CheckFoodConsumption(snake, food)) {
        // Grow the snake
        snake.Grow();
        
        // Consume the food
        food.Consume(food.GetPosition());
        
        // Generate new food at a random position
        food.Generate(Point{map.GetWidth(), map.GetHeight()});
    }
    
    // Game continues
    return true;
}