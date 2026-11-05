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
#include <algorithm>
#include <functional>

/**
 * @brief Constructs a new Food instance.
 */
Food::Food() : consumed_(true) {  // Start as consumed to trigger generation on first call
    // Seed the random number generator with current time
    rng_.seed(static_cast<unsigned int>(std::time(nullptr)));
}

/**
 * @brief Generates new food at a random position.
 * 
 * @param map_width Width of the game map
 * @param map_height Height of the game map
 * @param snake Current snake instance to avoid placing food on snake
 */
void Food::Generate(std::int32_t map_width, std::int32_t map_height, const Snake& snake) {
    if (map_width <= 0 || map_height <= 0) {
        return;
    }
    
    // Create a predicate to check if a position overlaps with snake
    auto is_overlapping = [&snake](const Point& pos) -> bool {
        const auto& snake_body = snake.GetBody();
        return std::any_of(snake_body.begin(), snake_body.end(),
                          [&pos](const Point& segment) { return segment.x == pos.x && segment.y == pos.y; });
    };
    
    // Generate a random position until we find one that doesn't overlap with snake
    std::uniform_int_distribution<std::int32_t> x_dist(0, map_width - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map_height - 1);
    
    Point candidate;
    do {
        candidate = Point(x_dist(rng_), y_dist(rng_));
    } while (is_overlapping(candidate));
    
    position_ = candidate;
    consumed_ = false;
}

/**
 * @brief Consumes the food, making it disappear.
 */
void Food::Consume() {
    consumed_ = true;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return The food position as a Point
 */
const Point& Food::GetPosition() const {
    return position_;
}

/**
 * @brief Checks if food is currently active (visible).
 * 
 * @return True if food is active, false otherwise
 */
bool Food::IsConsumed() const {
    return consumed_;
}