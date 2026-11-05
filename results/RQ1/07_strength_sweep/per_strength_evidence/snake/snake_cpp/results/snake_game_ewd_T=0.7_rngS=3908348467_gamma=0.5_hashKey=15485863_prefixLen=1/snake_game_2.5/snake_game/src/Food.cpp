#include "Food.h"
#include "Map.h"
#include "Snake.h"
#include <random>

Food::Food()
    : position_(0, 0),
      active_(false) {
}

void Food::generate(const Map& map, const Snake& snake) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<std::int32_t> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map.getHeight() - 1);
    
    // Generate a random position until we find one that doesn't collide with snake
    Point new_position;
    bool valid_position = false;
    
    while (!valid_position) {
        new_position = Point(x_dist(gen), y_dist(gen));
        valid_position = true;
        
        // Check if the new position is occupied by the snake
        for (const auto& segment : snake.getSegments()) {
            if (segment == new_position) {
                valid_position = false;
                break;
            }
        }
    }
    
    // Set the new position and activate the food
    position_ = new_position;
    active_ = true;
}

void Food::consume() {
    // Deactivate the food when consumed
    active_ = false;
}

Point Food::getPosition() const {
    return position_;
}

void Food::setPosition(const Point& pos) {
    position_ = pos;
}

bool Food::isActive() const {
    return active_;
}