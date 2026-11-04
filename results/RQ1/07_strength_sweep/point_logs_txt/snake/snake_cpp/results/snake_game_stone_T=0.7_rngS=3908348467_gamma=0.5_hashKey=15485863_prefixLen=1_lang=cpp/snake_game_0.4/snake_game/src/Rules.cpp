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
 * Initializes the rules manager with default settings.
 */
Rules::Rules()
    : is_running_(true),
      score_(0) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines if the snake's head is either out of bounds
 * or colliding with its own body.
 * 
 * @param snake Reference to the snake to check for collisions.
 * @param map Reference to the game map to check boundaries.
 * @return true if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with body
    const auto snake_body = snake.getBody();
    // Skip the first element (head) when checking for collision with body
    auto body_it = snake_body.begin() + 1;
    return std::find(body_it, snake_body.end(), head) != snake_body.end();
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * This method determines if the snake's head is currently at the same
 * position as the food.
 * 
 * @param snake Reference to the snake to check against food position.
 * @param food Reference to the food to check against snake position.
 * @return true if the snake has consumed the food, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return snake.getPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the game state transitions such as growing the snake
 * when food is consumed and updating game over conditions.
 * 
 * @param snake Reference to the snake to potentially grow.
 * @param food Reference to the food to potentially consume.
 * @param map Reference to the game map for boundary checks.
 * @return true if the game should continue, false if game over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        score_ += 10;  // Increase score when food is consumed
        food.generate(snake, map);  // Generate new food
    }
    
    return is_running_;
}