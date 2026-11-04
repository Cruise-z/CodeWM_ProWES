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
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with the map boundary.
 * 
 * @param snake Reference to the snake entity to check.
 * @param map Reference to the game map to check against.
 * @return True if the snake's head is outside the map boundaries; false otherwise.
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    auto head_position = snake.get_head_position();
    if (head_position.empty()) {
        return false;
    }
    
    std::pair<int, int> head_pair(head_position[0], head_position[1]);
    return map.is_boundary_collision(head_pair);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake Reference to the snake entity to check.
 * @return True if the snake's head has intersected with any of its body segments; false otherwise.
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.check_self_collision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity to check.
 * @param food Reference to the food entity to check.
 * @return True if the snake's head position matches the food position; false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_available()) {
        return false;
    }
    
    auto snake_head = snake.get_head_position();
    auto food_position = food.get_position();
    
    if (snake_head.empty() || food_position.empty()) {
        return false;
    }
    
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method evaluates all game rules and determines if the game should continue
 * or end. It also handles the logic for growing the snake when food is consumed.
 * 
 * @param snake Reference to the snake entity to update.
 * @param food Reference to the food entity to update.
 * @param map Reference to the game map for boundary checks.
 * @return True if the game should continue; false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (check_boundary_collision(snake, map)) {
        return false;
    }
    
    // Check for self collision
    if (check_self_collision(snake)) {
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
    
    // Game continues
    return true;
}