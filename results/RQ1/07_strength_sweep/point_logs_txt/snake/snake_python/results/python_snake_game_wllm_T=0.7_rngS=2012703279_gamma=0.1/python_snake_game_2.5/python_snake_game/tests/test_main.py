"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
import pygame
from unittest.mock import patch

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.running is False
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at the default position
    snake = Snake()
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved right by one segment
    expected_x = initial_head[0] + snake.segment_size
    expected_y = initial_head[1]
    
    assert snake.head == (expected_x, expected_y)


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with default parameters
    food = Food()
    
    # Generate new food
    food.generate_food()
    
    # Verify that food has a valid position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] >= 0
    assert food.position[1] >= 0
    assert food.position[0] < food.grid_width * food.segment_size
    assert food.position[1] < food.grid_height * food.segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game components
    collision = Collision()
    snake = Snake()
    food = Food()
    
    # Test no collision case
    result = collision.check_collision(snake, food)
    assert result == "NONE"
    
    # Test self collision case (by making snake collide with itself)
    # Move snake to create self collision
    snake.move()
    snake.move()
    snake.change_direction("UP")
    snake.move()
    
    # Manually set snake to have self collision
    snake._segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    # Check that self collision is detected
    result = collision.check_collision(snake, food)
    assert result == "SELF"


def test_runtime_wiring():
    """Test that the runtime entry point can be imported and called without errors."""
    # Mock pygame initialization to avoid actual display creation
    with patch('pygame.init') as mock_init, \
         patch('pygame.quit') as mock_quit, \
         patch('sys.exit') as mock_exit:
        
        # Import main function from Main.py
        from Main import main
        
        # Call main function - this should not raise an exception
        try:
            main()
        except SystemExit:
            # Expected behavior when sys.exit() is called
            pass
        
        # Verify that pygame was initialized and quit
        mock_init.assert_called_once()
        mock_quit.assert_called_once()
        mock_exit.assert_called_once()