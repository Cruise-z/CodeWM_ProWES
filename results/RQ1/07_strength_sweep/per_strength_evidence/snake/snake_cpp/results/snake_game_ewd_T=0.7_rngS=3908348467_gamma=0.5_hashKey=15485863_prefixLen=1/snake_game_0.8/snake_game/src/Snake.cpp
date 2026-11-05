#include "Snake.h"
#include "Map.h"
#include <algorithm>

Snake::Snake(const Map& map) : growing(false) {
    // Initialize snake at center of map
    int centerX = map.getWidth() / 2;
    int centerY = map.getHeight() / 2;
    
    // Create initial snake body with 3 segments
    body.push_back({centerX, centerY});
    body.push_back({centerX - 1, centerY});
    body.push_back({centerX - 2, centerY});
    
    // Initial direction is right
    direction = {1, 0};
}

void Snake::move() {
    if (body.empty()) return;
    
    // Calculate new head position based on current direction
    auto newHead = body.front();
    newHead.first += direction.first;
    newHead.second += direction.second;
    
    // Insert new head at the beginning
    body.insert(body.begin(), newHead);
    
    // Remove tail if not growing
    if (!growing) {
        body.pop_back();
    } else {
        // Reset growing flag after growing
        growing = false;
    }
}

void Snake::grow() {
    // Set growing flag to true so snake will extend on next move
    growing = true;
}

void Snake::changeDirection(std::pair<int, int> newDirection) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((newDirection.first != -direction.first) || 
        (newDirection.second != -direction.second)) {
        direction = newDirection;
    }
}

std::pair<int, int> Snake::getHead() const {
    if (body.empty()) {
        return {0, 0}; // Return default position if snake is empty
    }
    return body.front();
}

const std::vector<std::pair<int, int>>& Snake::getBody() const {
    return body;
}

bool Snake::collidesWithSelf() const {
    if (body.size() < 2) return false;
    
    auto head = body.front();
    
    // Check if head collides with any body segment (excluding head itself)
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i] == head) {
            return true;
        }
    }
    
    return false;
}

bool Snake::isAtPosition(int x, int y) const {
    return std::find(body.begin(), body.end(), std::make_pair(x, y)) != body.end();
}

void Snake::reset(const Map& map) {
    // Clear existing body
    body.clear();
    
    // Reinitialize snake at center of map
    int centerX = map.getWidth() / 2;
    int centerY = map.getHeight() / 2;
    
    // Create initial snake body with 3 segments
    body.push_back({centerX, centerY});
    body.push_back({centerX - 1, centerY});
    body.push_back({centerX - 2, centerY});
    
    // Reset direction to right
    direction = {1, 0};
    
    // Reset growing flag
    growing = false;
}