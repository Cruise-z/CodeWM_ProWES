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
 * Initializes the rules with default settings and game parameters.
 */
Rules::Rules() : is_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * This method determines whether the snake's head position is invalid,
 * either by colliding with its own body or going out of map bounds.
 * 
 * @param snake The snake object to check for collisions
 * @param map The game map to check against
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Point head = snake.getPosition();
    
    // Check if head is out of map bounds
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with any body segment
    std::vector<Point> bodyPositions = snake.getPositions();
    
    // Skip the head (first element) when checking for collisions with body
    for (size_t i = 1; i < bodyPositions.size(); ++i) {
        if (head.x == bodyPositions[i].x && head.y == bodyPositions[i].y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * Determines whether the snake's head position matches the food position,
 * indicating that the food has been consumed.
 * 
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    Point snakeHead = snake.getPosition();
    Point foodPosition = food.getPosition();
    
    return (snakeHead.x == foodPosition.x && snakeHead.y == foodPosition.y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake when
 * food is consumed, or ending the game when a collision occurs.
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map to reference
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions first
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate();
    }
    
    return is_running_;
}