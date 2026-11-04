#include "Food.h"
#include <random>

Food::Food() {
    // Initialize food at a default position
    position = std::make_pair(0, 0);
}

void Food::generate(const Snake& snake, int mapWidth, int mapHeight) {
    // Create a random number generator
    static std::random_device rd;
    static std::mt19937 gen(rd());
    std::uniform_int_distribution<> disX(0, mapWidth - 1);
    std::uniform_int_distribution<> disY(0, mapHeight - 1);
    
    // Generate a new position for food
    int newX, newY;
    bool validPosition = false;
    
    // Keep generating until we find a position not occupied by the snake
    while (!validPosition) {
        newX = disX(gen);
        newY = disY(gen);
        
        // Check if this position is occupied by the snake
        validPosition = true;
        for (const auto& segment : snake.getBody()) {
            if (segment.x == newX && segment.y == newY) {
                validPosition = false;
                break;
            }
        }
    }
    
    position = std::make_pair(newX, newY);
}

bool Food::consume(const Snake& snake) {
    // Check if snake's head is at the food position
    Point head = snake.getHead();
    if (head.x == position.first && head.y == position.second) {
        // Food consumed, generate new food
        return true;
    }
    return false;
}

std::pair<int, int> Food::getPosition() const {
    return position;
}

bool Food::isAtPosition(int x, int y) const {
    return (position.first == x && position.second == y);
}