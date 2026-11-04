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

Rules::Rules() {
    // Constructor implementation
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.getHeadPosition();
    
    // Check if head is within map bounds
    if (!map.isWithinBounds(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    auto body = snake.getBody(); // Assuming Snake has a getBody() method
    for (size_t i = 1; i < body.size(); ++i) {  // Start from index 1 to skip head
        if (body[i] == head_position) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get snake's head position
    auto head_position = snake.getHeadPosition();
    
    // Get food position
    auto food_position = food.getPosition();
    
    // Check if head position matches food position
    return (head_position == food_position);
}

void Rules::updateGameState(Snake& snake, Food& food) const {
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
}