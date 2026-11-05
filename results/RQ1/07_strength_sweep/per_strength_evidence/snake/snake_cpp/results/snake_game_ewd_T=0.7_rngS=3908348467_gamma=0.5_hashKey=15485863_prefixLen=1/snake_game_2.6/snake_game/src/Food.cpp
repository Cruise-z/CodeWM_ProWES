#include "Food.h"
#include <random>

Food::Food() : position_(0, 0) {
    // Default constructor initializes food at (0,0)
}

void Food::generate(int max_x, int max_y) {
    // Create random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> dis_x(0, max_x - 1);
    std::uniform_int_distribution<> dis_y(0, max_y - 1);
    
    // Generate new random position
    position_ = std::make_pair(dis_x(gen), dis_y(gen));
}

void Food::consume(int max_x, int max_y) {
    // When food is consumed, generate new position
    generate(max_x, max_y);
}

std::pair<int, int> Food::getPosition() const {
    return position_;
}

void Food::setPosition(int x, int y) {
    position_ = std::make_pair(x, y);
}