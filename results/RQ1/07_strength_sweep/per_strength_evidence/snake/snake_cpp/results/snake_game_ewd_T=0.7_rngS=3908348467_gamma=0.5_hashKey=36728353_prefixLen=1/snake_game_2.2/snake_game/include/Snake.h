#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

/**
 * @brief Represents a direction for snake movement.
 */
enum class Direction : int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Represents a 2D point.
 */
struct Point {
    int16_t x;
    int16_t y;

    Point(int16_t x, int16_t y) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake object with default size and position.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * @param direction The direction to move the snake.
     */
    void move(Direction direction);

    /**
     * @brief Makes the snake grow by one segment.
     */
    void grow();

    /**
     * @brief Sets the position of the snake's head.
     * @param position The new position for the snake's head.
     */
    void setPosition(const Point& position);

    /**
     * @brief Gets the current position of the snake's head.
     * @return The position of the snake's head.
     */
    Point getPosition() const;

    /**
     * @brief Gets the current length of the snake.
     * @return The length of the snake.
     */
    uint16_t getLength() const;

    /**
     * @brief Gets the body segments of the snake.
     * @return Vector containing all body segments.
     */
    const std::vector<Point>& getBody() const;

private:
    std::vector<Point> body_; ///< Body segments of the snake
    Direction current_direction_; ///< Current movement direction
    static constexpr uint16_t initial_length_ = 3; ///< Initial snake length
};

#endif // SNAKE_H