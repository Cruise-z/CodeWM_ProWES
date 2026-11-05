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

#include "Food.h"
#include <random>
#include <algorithm>

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position.
 */
Food::Food()
    : position_({0, 0}),
      consumed_(true) {  // Start as consumed to trigger generation on first use
}

/**
 * @brief Generates new food at a random position.
 * 
 * Places the food at a new random location on the game map,
 * ensuring it doesn't overlap with the snake's body.
 * 
 * @param snake_body The current body positions of the snake.
 * @param map_width The width of the game map.
 * @param map_height The height of the game map.
 */
void Food::generate(const std::vector<std::vector<std::int32_t>>& snake_body,
                    std::int32_t map_width,
                    std::int32_t map_height) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    // Keep generating until we find a non-overlapping position
    bool valid_position = false;
    while (!valid_position) {
        // Generate random position
        position_[0] = x_dist(gen);
        position_[1] = y_dist(gen);
        
        // Check if position overlaps with snake body
        valid_position = std::none_of(snake_body.begin(), snake_body.end(),
                                      [this](const std::vector<std::int32_t>& segment) {
                                          return segment[0] == position_[0] && 
                                                 segment[1] == position_[1];
                                      });
    }
    
    // Mark food as not consumed
    consumed_ = false;
}

/**
 * @brief Consumes the food and returns its position.
 * 
 * Marks the food as consumed and returns its position.
 * After consumption, the food should be regenerated.
 * 
 * @return The position of the consumed food as a vector [x, y].
 */
std::vector<std::int32_t> Food::consume() {
    consumed_ = true;
    return position_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The position of the food as a vector [x, y].
 */
const std::vector<std::int32_t>& Food::get_position() const {
    return position_;
}

/**
 * @brief Checks if food has been consumed.
 * 
 * @return true if food has been consumed, false otherwise.
 */
bool Food::is_consumed() const {
    return consumed_;
}