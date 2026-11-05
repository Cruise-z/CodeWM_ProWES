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
 * @brief Checks if the snake has collided with boundaries or itself
 * 
 * @param snake The snake to check for collision
 * @param map The game map with boundaries
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is within map boundaries
    if (!isWithinBoundaries(snake.getPosition(), map)) {
        return true;
    }
    
    // Check if snake collides with itself
    Point head = snake.getPosition();
    auto segments = snake.getSegments();
    
    // Start from index 1 to skip head segment
    for (std::size_t i = 1; i < segments.size(); ++i) {
        if (segments[i].x == head.x && segments[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food
 * 
 * @param snake The snake whose head position is checked
 * @param food The food item to check against
 * @return true if snake head is at food position, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    Point snake_head = snake.getPosition();
    Point food_position = food.getPosition();
    
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

/**
 * @brief Updates the game state based on current conditions
 * 
 * This method handles game state transitions such as:
 * - Snake growth after consuming food
 * - Game over conditions (collision)
 * 
 * @param snake Reference to the snake to potentially grow
 * @param food Reference to the food to possibly consume
 * @param map Reference to the map for boundary checks
 * @return true if game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collision first
    if (checkCollision(snake, map)) {
        return false; // Game over
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food at a different position
        food.generate(map.getWidth(), map.getHeight(), snake);
    }
    
    return true; // Game continues
}

/**
 * @brief Helper method to check if a point is within map boundaries
 * 
 * @param point Point to check
 * @param map The game map
 * @return true if point is within map boundaries, false otherwise
 */
bool Rules::isWithinBoundaries(const Point& point, const Map& map) const {
    return (point.x >= 0 && point.x < map.getWidth() && 
            point.y >= 0 && point.y < map.getHeight());
}