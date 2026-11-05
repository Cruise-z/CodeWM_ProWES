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
    static std::uniform_int_distribution<> dis_x(0, map.getWidth() - 1);
    static std::uniform_int_distribution<> dis_y(0, map.getHeight() - 1);
    
    // Keep generating until we find a position not occupied by snake
    Position new_position;
    bool valid_position = false;
    
    while (!valid_position) {
        new_position = Position(dis_x(gen), dis_y(gen));
        valid_position = true;
        
        // Check if the position is occupied by the snake
        if (map.isOccupiedBySnake(new_position, snake.getSegments())) {
            valid_position = false;
        }
    }
    
    position_ = new_position;
    consumed_ = false;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isConsumed() const {
    return consumed_;
}