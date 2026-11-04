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

/**
 * @brief Constructs a new Food instance.
 * 
 * Initializes the food with a default position. The actual position
 * should be set by calling Generate() method.
 */
Food::Food()
    : position_{0, 0}, is_available_{false} {
}

/**
 * @brief Generates food at a random valid position on the map.
 * 
 * This method generates a new food position that is not occupied
 * by the snake or any other obstacle.
 * 
 * @param map The game map to generate food on
 * @return Point The coordinates where the food was generated
 */
Point Food::Generate(const Map& map) {
    // Simple random generation - in a real game this would be more sophisticated
    // and avoid placing food on snake segments
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dist(0, map.GetWidth() - 1);
    std::uniform_int_distribution<> y_dist(0, map.GetHeight() - 1);
    
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
    
    is_available_ = true;
    return position_;
}

/**
 * @brief Consumes the food at the current position.
 * 
 * Marks the food as consumed. After calling this method, the food
 * should be regenerated before the next game tick.
 */
void Food::Consume() {
    is_available_ = false;
}

/**
 * @brief Checks if the food is currently available.
 * 
 * @return true if the food is available, false otherwise
 */
bool Food::IsAvailable() const {
    return is_available_;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point The coordinates of the food
 */
Point Food::GetPosition() const {
    return position_;
}