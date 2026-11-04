#include "Food.h"
#include <random>

Food::Food(const Map& map)
    : alive_(false),
      map_(map) {
    // Food is initially not alive
}

void Food::generate() {
    // Generate food at a random valid position
    position_ = generateRandomPosition();
    alive_ = true;
}

void Food::consume() {
    // Mark food as consumed
    alive_ = false;
}

Position Food::getPosition() const {
    return position_;
}

bool Food::isAlive() const {
    return alive_;
}

void Food::setPosition(const Position& pos) {
    position_ = pos;
    alive_ = true;
}

Position Food::generateRandomPosition() const {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    
    // Generate random x and y coordinates within map bounds
    std::uniform_int_distribution<> xDist(0, map_.getWidth() - 1);
    std::uniform_int_distribution<> yDist(0, map_.getHeight() - 1);
    
    // Create and return the random position
    return Position(xDist(gen), yDist(gen));
}