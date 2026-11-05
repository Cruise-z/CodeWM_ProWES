"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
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
    screen_size = (800, 600)
    
    # Act
    game = Game(screen_size)
    
    # Assert
    assert game is not None
    assert game._screen_size == screen_size
    assert game._snake is not None
    assert game._food is not None
    assert game._boundaries == screen_size


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    # Arrange
    initial_position = (400, 300)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake is not None
    assert snake.head == initial_position
    assert snake.segments == [initial_position]
    assert snake.is_alive is True


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    # Arrange
    grid_size = (800, 600)
    segment_size = 20
    
    # Act
    food = Food(grid_size, segment_size)
    
    # Assert
    assert food is not None
    assert food.position is not None
    assert food.is_eaten is False


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    snake = Snake((100, 100))
    food = Food((800, 600))
    
    # Act & Assert
    # Test food collision
    food._position = snake.head
    assert Collision.check_food_collision(snake, food) is True
    
    # Test boundary collision
    snake_borders = Snake((-10, 100))
    boundaries = (800, 600)
    assert Collision.check_boundary_collision(snake_borders, boundaries) is True
    
    # Test self collision (snake with itself)
    snake_self = Snake((100, 100))
    snake_self.grow()  # Make snake longer
    assert Collision.check_self_collision(snake_self) is False


def test_game_run_method():
    """Test that game run method can be called without errors."""
    # Arrange
    game = Game()
    
    # Mock pygame functions to avoid actual rendering
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.display.flip'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get:
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Act
        result = game.run_game()
        
        # Assert
        assert result in ["game_over", "quit"]