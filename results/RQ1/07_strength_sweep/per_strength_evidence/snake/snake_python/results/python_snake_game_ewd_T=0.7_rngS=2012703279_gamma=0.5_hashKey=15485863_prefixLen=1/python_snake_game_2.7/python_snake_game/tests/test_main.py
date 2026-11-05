"""
Automated tests for the Python Snake Game.

This module contains protocol-compliant tests that verify the basic
runtime wiring and one small core rule of the snake game.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    initial_position = (400, 300)
    
    # Act
    game = Game(screen_width, screen_height, initial_position)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.snake.head == initial_position
    assert game.score == 0
    assert game.running is False


def test_snake_movement():
    """Test that the Snake class can move in different directions."""
    # Arrange
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Act & Assert - Test initial direction (right)
    assert snake.direction == (1, 0)
    snake.move()
    assert snake.head == (220, 200)
    
    # Change direction up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (220, 180)
    
    # Change direction left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (200, 180)


def test_snake_growth():
    """Test that the Snake class can grow when eating food."""
    # Arrange
    initial_position = (200, 200)
    snake = Snake(initial_position)
    
    # Act
    initial_segments = len(snake.segments)
    snake.grow()
    final_segments = len(snake.segments)
    
    # Assert
    assert final_segments == initial_segments + 1
    assert snake.segments[-1] == initial_position  # Tail should be at initial position


def test_food_generation():
    """Test that the Food class can generate new positions."""
    # Arrange
    screen_width = 800
    screen_height = 600
    food = Food(screen_width, screen_height)
    
    # Act
    initial_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert initial_position != new_position
    assert 0 <= new_position[0] < screen_width
    assert 0 <= new_position[1] < screen_height


def test_wall_collision():
    """Test that Collision.check_wall_collision works correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    snake = Snake((0, 0))
    
    # Act & Assert - Test collision at boundary
    assert Collision.check_wall_collision(snake, screen_width, screen_height) is True
    
    # Test no collision at center
    snake = Snake((400, 300))
    assert Collision.check_wall_collision(snake, screen_width, screen_height) is False


def test_self_collision():
    """Test that Collision.check_self_collision works correctly."""
    # Arrange
    snake = Snake((200, 200))
    snake.grow()  # Make snake longer to test collision
    
    # Act & Assert - Test collision when snake bites itself
    # Simulate head position matching body segment
    snake._segments[1] = snake.head  # Make head equal to first body segment
    assert Collision.check_self_collision(snake) is True
    
    # Test no collision when snake doesn't bite itself
    snake._segments[1] = (180, 200)  # Different position
    assert Collision.check_self_collision(snake) is False


def test_food_collision():
    """Test that Collision.check_food_collision works correctly."""
    # Arrange
    snake = Snake((200, 200))
    food = Food(800, 600)
    food.position = (200, 200)  # Position food at snake head
    
    # Act & Assert - Test collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Test no collision
    food.position = (300, 300)  # Different position
    assert Collision.check_food_collision(snake, food) is False


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock')
def test_game_run(mock_clock, mock_flip, mock_event_get):
    """Test that the game runs without crashing."""
    # Arrange
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT),
    ]
    mock_clock_instance = MagicMock()
    mock_clock.return_value = mock_clock_instance
    
    game = Game(800, 600, (400, 300))
    
    # Act
    result = game.run_game()
    
    # Assert
    assert result == "quit"
    mock_clock_instance.tick.assert_called_once_with(10)