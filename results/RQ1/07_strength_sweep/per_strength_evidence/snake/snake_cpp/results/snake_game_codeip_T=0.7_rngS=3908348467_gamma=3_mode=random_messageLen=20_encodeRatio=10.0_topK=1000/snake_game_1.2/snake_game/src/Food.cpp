#include "Food.h"
#include <random>

Food::Food() : position_{0, 0} {
    // Food position will be generated later
}

Position Food::get_position() const {
    return position_;
}

void Food::generate(const Map& map) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Create distributions for x and y coordinates
    std::uniform_int_distribution<> x_dist(0, map.get_width() - 1);
    std::uniform_int_distribution<> y_dist(0, map.get_height() - 1);
    
    // Generate random position
    position_.x = x_dist(gen);
    position_.y = y_dist(gen);
}