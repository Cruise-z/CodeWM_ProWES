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
 * Initializes the food with a default position.
 */
Food::Food() : position_(0, 0) {
}

/**
 * @brief Generates food at a random position on the map.
 * 
 * This method places the food at a random position that is not occupied
 * by the snake's body.
 */
void Food::generate() {
    // In a real implementation, this would ensure the food doesn't spawn on the snake
    // For now, we'll just generate a random position within typical bounds
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis_x(0, 19);  // Assuming 20x20 map
    static std::uniform_int_distribution<> dis_y(0, 19);
    
    position_.x = dis_x(gen);
    position_.y = dis_y(gen);
}

/**
 * @brief Consumes the food item.
 * 
 * This method marks the food as consumed and prepares it for regeneration.
 */
void Food::consume() {
    // In a more complex implementation, this might reset some internal state
    // For now, we just mark it as consumed by setting it to an invalid position
    // or simply rely on generate() to set a new position
    position_.x = -1;
    position_.y = -1;
}

/**
 * @brief Gets the current position of the food.
 * 
 * @return Point representing the food position
 */
Point Food::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the food.
 * 
 * @param position New food position
 */
void Food::setPosition(const Point& position) {
    position_ = position;
}