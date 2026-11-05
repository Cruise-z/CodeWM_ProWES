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

Rules::Rules()
    : move_count_(0) {
}

bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake's head is out of bounds
    if (!map.isInBounds(snake.getPosition())) {
        return true;
    }
    
    // Check if snake collides with itself
    // Compare head position with all other body segments
    auto body = snake.getBody();
    auto head_pos = snake.getPosition();
    
    // Skip the first element (head) as it's always equal to head_pos
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head_pos) {
            return true;
        }
    }
    
    return false;
}

bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if snake head position matches food position
    return snake.getPosition() == food.getPosition();
}

bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Increment move counter
    ++move_count_;
    
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate();
    }
    
    // Move the snake
    snake.move();
    
    // Check if maximum moves reached (optional enhancement)
    if (move_count_ >= MAX_MOVES) {
        return false;  // Game over due to max moves
    }
    
    return true;  // Continue game
}