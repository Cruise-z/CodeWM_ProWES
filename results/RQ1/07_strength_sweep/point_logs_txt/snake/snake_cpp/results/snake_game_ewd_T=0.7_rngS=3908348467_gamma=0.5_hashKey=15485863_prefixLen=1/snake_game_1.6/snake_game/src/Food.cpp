#include "Food.h"
#include <random>

Food::Food()
    : is_available_(false) {
    // Initialize random seed
    static std::random_device rd;
    static std::mt19937 gen(rd());
    static std::uniform_int_distribution<> dis(0, 1);
    // This ensures we have a random number generator ready
}

void Food::Generate(std::size_t map_width, std::size_t map_height) {
    // Ensure valid map dimensions
    if (map_width == 0 || map_height == 0) {
        return;
    }
    
    // Initialize random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> x_dis(0, static_cast<int>(map_width - 1));
    std::uniform_int_distribution<> y_dis(0, static_cast<int>(map_height - 1));
    
    // Generate random position within map bounds
    position_ = Point(x_dis(gen), y_dis(gen));
    
    // Mark food as available
    is_available_ = true;
}

void Food::Consume() {
    // Mark food as unavailable when consumed
    is_available_ = false;
}

const Point& Food::GetPosition() const {
    // Return the current position of the food
    return position_;
}

bool Food::IsAvailable() const {
    // Return whether food is currently available
    return is_available_;
}