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
    initial_position = (400, 300)
    
    # Act
    game = Game(screen_width, screen_height, initial_position)
    
    # Assert
    assert game.score == 0
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_segments = snake.segments
    snake.move()
    
    # Assert
    # Snake should have moved one segment size in the default direction (right)
    expected_head = (120, 100)  # 100 + 20 (segment size)
    assert snake.head == expected_head
    
    # Original segments should not be modified
    assert original_segments == [(100, 100)]


def test_food_generation():
    """Test that Food can be generated at valid positions."""
    # Arrange
    food = Food()
    bounds = (800, 600)
    snake_segments = [(100, 100), (80, 100)]
    
    # Act
    food.generate_food(bounds, snake_segments)
    
    # Assert
    # Food should be generated
    assert food.position != (0, 0)
    assert food.position not in snake_segments


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake((100, 100))
    food = Food()
    food._position = (120, 100)  # Place food adjacent to snake head
    
    # Act & Assert
    # Snake should not collide with food initially
    assert not Collision.check_snake_food_collision(snake, food)
    
    # Move snake to food position
    snake.move()
    
    # Snake should now collide with food
    assert Collision.check_snake_food_collision(snake, food)


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_length = len(snake.segments)
    snake.grow()
    
    # Assert
    assert len(snake.segments) == original_length + 1
    # Tail should be duplicated
    assert snake.segments[-1] == snake.segments[-2]


def test_snake_direction_change():
    """Test that the Snake can change direction."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    original_direction = snake._direction
    snake.change_direction((0, -1))  # Change to up
    
    # Assert
    # Direction should be updated on next move
    snake.move()
    assert snake._direction == (0, -1)
    
    # Should not allow 180-degree turn
    snake.change_direction((0, 1))  # Try to go down (opposite)
    snake.move()
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_game_over_conditions():
    """Test basic game over conditions through collision checks."""
    # Arrange
    game = Game(800, 600, (100, 100))
    
    # Act & Assert
    # Test boundary collision (snake head at edge)
    game._snake = Snake((0, 100))  # Head at left edge
    collision_result = Collision.check_snake_boundary_collision(game._snake, (800, 600))
    assert collision_result is True
    
    # Test self collision (snake head collides with body)
    game._snake = Snake((100, 100))
    game._snake.grow()  # Create a body segment
    game._snake.move()  # Move head to body position
    collision_result = Collision.check_snake_self_collision(game._snake)
    assert collision_result is True