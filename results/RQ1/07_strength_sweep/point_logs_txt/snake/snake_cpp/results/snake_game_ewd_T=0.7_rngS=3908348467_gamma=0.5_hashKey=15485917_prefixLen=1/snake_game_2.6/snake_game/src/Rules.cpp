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
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * This method determines whether the snake's head position is outside
 * the map boundaries or intersects with any part of its own body.
 * 
 * @param snake Reference to the snake object to check
 * @param map Reference to the game map
 * @return true if collision occurred, false otherwise
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check boundary collision
    if (!map.is_within_boundaries(snake.get_position())) {
        return true;
    }
    
    // Check self collision (skip the head)
    for (size_t i = 1; i < snake.get_body().size(); ++i) {
        if (snake.get_position().x == snake.get_body()[i].x &&
            snake.get_position().y == snake.get_body()[i].y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * Determines whether the snake's head position matches the food position.
 * 
 * @param snake Reference to the snake object
 * @param food Reference to the food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    return (snake.get_position().x == food.get_position().x &&
            snake.get_position().y == food.get_position().y);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method performs necessary state transitions such as growing
 * the snake when food is consumed, or ending the game if a collision occurs.
 * 
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @param map Reference to the game map
 * @param game_over Reference to a boolean flag indicating if game is over
 * @return true if game state was updated successfully, false otherwise
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& game_over) const {
    // Check for collision first
    if (check_collision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        snake.grow();
        food.consume();
        food.generate(map.get_width(), map.get_height(), snake);
    }
    
    return true;
}