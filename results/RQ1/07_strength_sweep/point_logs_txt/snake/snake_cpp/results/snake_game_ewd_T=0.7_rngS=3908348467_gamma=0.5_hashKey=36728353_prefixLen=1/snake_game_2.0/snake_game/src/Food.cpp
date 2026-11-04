#include "Food.h"
#include <random>

Food::Food()
    : position_(0, 0)
    , consumed_(true) {  // Start as consumed so it gets generated on first call
}

void Food::generate(const Snake& snake, const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distribution for valid coordinates
    std::uniform_int_distribution<std::int32_t> x_dist(0, map.getWidth() - 1);
    std::uniform_int_distribution<std::int32_t> y_dist(0, map.getHeight() - 1);
    
    bool valid_position = false;
    Point new_position;
    
    // Keep generating until we find a valid position
    while (!valid_position) {
        new_position = Point(x_dist(gen), y_dist(gen));
        
        // Check if the position is not occupied by the snake
        if (!snake.getBody().empty()) {
            bool occupied = false;
            for (const auto& segment : snake.getBody()) {
                if (segment == new_position) {
                    occupied = true;
                    break;
                }
            }
            if (!occupied) {
                valid_position = true;
            }
        } else {
            // If snake is empty, any position is valid
            valid_position = true;
        }
    }
    
    position_ = new_position;
    consumed_ = false;
}

Point Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}