#include "Snake.h"
#include <stdexcept>

Snake::Snake() : direction(1, 0) {  // Start moving right by default
    // Initialize snake with a single segment at origin
    body.push_back(Point(0, 0));
}

void Snake::move() {
    if (body.empty()) {
        return;
    }
    
    // Calculate new head position based on direction
    Point newHead = body.front();
    newHead.x += direction.x;
    newHead.y += direction.y;
    
    // Insert new head at the beginning of the body
    body.insert(body.begin(), newHead);
    
    // Remove the tail (last segment)
    body.pop_back();
}

void Snake::grow() {
    if (body.empty()) {
        return;
    }
    
    // Add a new segment at the tail position
    Point tail = body.back();
    body.push_back(tail);
}

Point Snake::getHead() const {
    if (body.empty()) {
        return Point(0, 0);
    }
    return body.front();
}

const std::vector<Point>& Snake::getBody() const {
    return body;
}

void Snake::setDirection(const Point& newDirection) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((newDirection.x != 0 && direction.x == 0) || 
        (newDirection.y != 0 && direction.y == 0)) {
        direction = newDirection;
    }
}

Point Snake::getDirection() const {
    return direction;
}

bool Snake::checkSelfCollision() const {
    if (body.size() < 2) {
        return false;
    }
    
    Point head = getHead();
    
    // Check if head collides with any body segment except the tail
    for (size_t i = 1; i < body.size(); ++i) {
        if (head.x == body[i].x && head.y == body[i].y) {
            return true;
        }
    }
    
    return false;
}