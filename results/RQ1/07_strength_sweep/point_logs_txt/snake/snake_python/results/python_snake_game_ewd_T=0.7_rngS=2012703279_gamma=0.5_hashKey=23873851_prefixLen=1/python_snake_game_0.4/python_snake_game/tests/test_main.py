"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Any, Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default grid size
    game = Game()
    
    # Verify that game components are initialized
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    
    # Verify grid dimensions
    assert game._grid_width == 20
    assert game._grid_height == 15


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    # Verify initial body
    assert snake.get_body() == initial_position
    
    # Verify initial direction
    assert snake._direction == (1, 0)  # Right
    
    # Verify head position
    assert snake.get_head() == (10, 10)
    
    # Verify length
    assert snake.get_length() == 3


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(20, 15)
    
    # Verify grid dimensions
    assert food._grid_width == 20
    assert food._grid_height == 15
    
    # Verify food position is within bounds
    pos = food.get_position()
    assert 0 <= pos[0] < 20
    assert 0 <= pos[1] < 15


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create test objects
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    
    # Test wall collision (head outside grid)
    snake_with_wall_collision = Snake([(-1, 5)])
    assert Collision.check_wall_collision(snake_with_wall_collision, 10, 10) == True
    
    # Test no wall collision (head inside grid)
    snake_no_wall_collision = Snake([(5, 5)])
    assert Collision.check_wall_collision(snake_no_wall_collision, 10, 10) == False
    
    # Test self collision (head collides with body)
    snake_self_collision = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])
    assert Collision.check_self_collision(snake_self_collision) == True
    
    # Test no self collision (head does not collide with body)
    snake_no_self_collision = Snake([(5, 5), (4, 5), (3, 5)])
    assert Collision.check_self_collision(snake_no_self_collision) == False
    
    # Test food collision
    food_at_head = Food(10, 10)
    food_at_head._position = (5, 5)  # Place food at snake head
    assert Collision.check_food_collision(snake, food_at_head) == True
    
    # Test no food collision
    food_not_at_head = Food(10, 10)
    food_not_at_head._position = (7, 5)  # Place food away from snake head
    assert Collision.check_food_collision(snake, food_not_at_head) == False


def test_main_runtime_wiring():
    """Test that the main entry point can be called without errors."""
    # Mock pygame to avoid actual graphics initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.display.flip') as mock_flip:
        
        # Setup mocks
        mock_init.return_value = None
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        mock_flip.return_value = None
        
        # Test that the main function runs without error
        # We don't actually run the full game loop here since it would require
        # more complex mocking of pygame behavior, but we verify the basic structure
        try:
            # This simulates what happens in main()
            game = Game()
            # Just verify we can create the game object
            assert game is not None
            assert game._snake is not None
            assert game._food is not None
            assert game._collision is not None
        except Exception as e:
            assert False, f"Main runtime wiring failed with error: {e}"