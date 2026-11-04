"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._segment_size == segment_size


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (400, 300)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake._segment_size == segment_size
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    segment_size = 20
    
    # Act
    food = Food(segment_size)
    
    # Assert
    assert food._segment_size == segment_size
    assert food._position == (0, 0)
    assert food._generated is False


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    # Act & Assert
    # Just verify that we can create an instance
    collision = Collision()
    assert collision is not None


def test_snake_movement():
    """Test that the Snake can move correctly."""
    # Arrange
    initial_position = (400, 300)
    snake = Snake(initial_position, 20)
    
    # Act
    snake.move()
    
    # Assert
    expected_position = (420, 300)  # Moving right by 20 pixels
    assert snake.head == expected_position


def test_snake_growth():
    """Test that the Snake can grow correctly."""
    # Arrange
    initial_position = (400, 300)
    snake = Snake(initial_position, 20)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_position  # Tail should be at original head position


def test_food_generation():
    """Test that Food can be generated at a valid position."""
    # Arrange
    segment_size = 20
    food = Food(segment_size)
    bounds = (800, 600)
    snake_segments = [(400, 300), (380, 300)]  # Snake occupying two positions
    
    # Act
    food.generate_food(bounds, snake_segments)
    
    # Assert
    assert food._generated is True
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0
    assert food.position not in snake_segments


def test_collision_detection():
    """Test that Collision can detect collisions correctly."""
    # Arrange
    snake = Snake((400, 300), 20)
    food = Food(20)
    food._position = (400, 300)  # Place food at snake head
    collision = Collision()
    bounds = (800, 600)
    
    # Act & Assert
    # Should collide when snake head touches food
    assert collision.check_collision(snake, food, bounds) is True
    
    # Move snake away from food
    snake.move()
    # Should not collide now
    assert collision.check_collision(snake, food, bounds) is False


def test_game_over_condition():
    """Test that game over condition is properly detected."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act
    # Simulate a collision with boundaries by directly manipulating snake
    game._snake._segments = [(0, 0)]  # Snake head at boundary
    game._snake._direction = (-1, 0)  # Moving left into boundary
    game._snake.move()
    
    # Update game state
    game._update_game_state()
    
    # Assert
    assert game.game_over is True


def test_score_increases_when_eating_food():
    """Test that score increases when snake eats food."""
    # Arrange
    game = Game(800, 600, 20)
    food = Food(20)
    food._position = (400, 300)
    game._food = food  # Replace with our test food
    
    # Act
    # Manually trigger collision with food
    game._snake._segments = [(400, 300)]
    game._update_game_state()
    
    # Assert
    assert game.score == 10
    assert len(game._snake.segments) == 2  # Snake should have grown


def test_direction_change_prevents_180_turn():
    """Test that snake cannot turn 180 degrees."""
    # Arrange
    snake = Snake((400, 300), 20)
    
    # Act
    # Try to turn 180 degrees (should be ignored)
    snake.change_direction((0, 1))  # Try to go down
    snake.change_direction((0, -1))  # Try to go up (180 degree turn)
    snake.move()
    
    # Assert
    # Direction should remain the same (right)
    assert snake._direction == (1, 0)


def test_boundary_collision_detection():
    """Test that boundary collisions are detected correctly."""
    # Arrange
    snake = Snake((0, 300), 20)  # Snake head at left boundary
    bounds = (800, 600)
    collision = Collision()
    
    # Act & Assert
    # Should collide with left boundary
    assert collision.check_collision(snake, Food(20), bounds) is True


def test_self_collision_detection():
    """Test that self-collisions are detected correctly."""
    # Arrange
    snake = Snake((400, 300), 20)
    # Create a snake that will collide with itself
    snake._segments = [(400, 300), (380, 300), (360, 300), (340, 300)]
    snake._direction = (1, 0)  # Moving right
    snake._next_direction = (1, 0)
    snake.move()  # Move to make head hit body
    
    # Act & Assert
    # This should be handled by the snake's own collision detection
    assert snake.check_collision((800, 600)) is True