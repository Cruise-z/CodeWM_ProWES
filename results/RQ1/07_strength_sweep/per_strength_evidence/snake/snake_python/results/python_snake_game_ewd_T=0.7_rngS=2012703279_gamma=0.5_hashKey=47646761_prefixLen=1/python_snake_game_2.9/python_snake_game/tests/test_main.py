"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring protocol compliance.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game initializes correctly with default parameters."""
    game = Game()
    
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((10, 10))
    
    # Initial position should be at (10, 10)
    assert snake.get_position() == (10, 10)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Position should be at (11, 10)
    assert snake.get_position() == (11, 10)


def test_food_generation():
    """Test food generation avoids snake segments."""
    snake = Snake((10, 10))
    food = Food(20, 15)
    
    # Generate food avoiding snake segments
    food.generate_food(snake.get_segments())
    
    # Food position should not be at snake head
    assert food.get_position() != (10, 10)


def test_collision_with_wall():
    """Test collision detection with game boundaries."""
    collision = Collision(20, 15)
    snake = Snake((-1, 10))  # Head position outside left boundary
    
    # Should detect collision with wall
    assert collision.check_collision_with_wall(snake) is True
    
    # Test with valid position
    snake = Snake((10, 10))
    assert collision.check_collision_with_wall(snake) is False


def test_collision_with_self():
    """Test collision detection with snake's own body."""
    snake = Snake((10, 10))
    snake.grow()  # Add a segment
    snake.move()  # Move to create potential self-collision
    
    # No self-collision initially
    assert snake.check_collision_with_self() is False
    
    # Manually set up self-collision scenario
    snake._segments = [(10, 10), (11, 10), (10, 10)]  # Head collides with body
    assert snake.check_collision_with_self() is True


def test_collision_with_food():
    """Test collision detection with food."""
    snake = Snake((10, 10))
    food = Food(20, 15)
    food._position = (10, 10)  # Place food at snake head position
    
    collision = Collision(20, 15)
    
    # Should detect collision with food
    assert collision.check_collision_with_food(snake, food) is True
    
    # Place food elsewhere
    food._position = (15, 15)
    assert collision.check_collision_with_food(snake, food) is False


def test_game_run_method():
    """Test that game run method executes without errors."""
    game = Game()
    
    # Mock pygame functions to avoid actual display initialization
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip') as mock_flip:
        
        # Setup mocks
        mock_screen = MagicMock()
        mock_set_mode.return_value = mock_screen
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # This should not raise any exceptions
        result = game.run_game()
        
        # Verify result is a string
        assert isinstance(result, str)
        assert "Game Over!" in result