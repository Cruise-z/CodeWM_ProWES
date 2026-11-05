"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the main entry point
works correctly and that core game logic functions as expected.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_main_runtime_wiring():
    """
    Test the basic runtime wiring by ensuring the main entry point
    can be imported and executed without errors.
    """
    # This test mainly ensures that imports work correctly
    # and the basic structure is intact
    
    # Verify that Game class can be instantiated
    game = Game()
    assert isinstance(game, Game)
    
    # Verify that Snake, Food, and Collision classes can be instantiated
    snake = Snake()
    food = Food()
    collision = Collision()
    
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_snake_movement_and_growth():
    """
    Test the core rule: snake movement and growth functionality.
    """
    # Create a snake at initial position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_segments()) == 1
    
    # Move the snake
    snake.move()
    assert snake.get_head_position() == (120, 100)  # Moving right
    
    # Grow the snake
    snake.grow()
    assert len(snake.get_segments()) == 2
    assert snake.get_segments()[-1] == (100, 100)  # Tail should be at original head position
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.get_head_position() == (120, 80)


def test_food_generation():
    """
    Test the core rule: food generation logic.
    """
    # Create food with specific grid size
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Verify initial food position
    pos = food.get_position()
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert pos[0] % 20 == 0  # Should be multiple of segment size
    assert pos[1] % 20 == 0
    
    # Generate new food position
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Position might change, but should still be valid
    assert isinstance(new_pos, tuple)
    assert len(new_pos) == 2
    assert new_pos[0] % 20 == 0
    assert new_pos[1] % 20 == 0


def test_collision_detection():
    """
    Test the core rule: collision detection between snake and boundaries.
    """
    # Create collision detector
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Test boundary collision - snake head outside window
    segments = [(800, 100)]  # Head beyond right boundary
    result = collision.check_boundary_collision(segments, 800, 600)
    assert result is True
    
    # Test boundary collision - snake head below window
    segments = [(100, 600)]  # Head below bottom boundary
    result = collision.check_boundary_collision(segments, 800, 600)
    assert result is True
    
    # Test boundary collision - snake head inside window
    segments = [(100, 100)]  # Head inside window
    result = collision.check_boundary_collision(segments, 800, 600)
    assert result is False


def test_snake_self_collision():
    """
    Test the core rule: snake self collision detection.
    """
    # Create snake
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Add some segments to create a body
    snake.move()  # Now at (120, 100)
    snake.move()  # Now at (140, 100)
    
    # Check no self collision yet
    segments = snake.get_segments()
    collision = Collision()
    result = collision.check_self_collision(segments)
    assert result is False
    
    # Manually create a self collision scenario
    # This simulates the case where snake head would collide with its own body
    # We'll directly test this logic
    test_segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Head collides with itself
    result = collision.check_self_collision(test_segments)
    assert result is True


def test_game_initialization():
    """
    Test that Game class can be properly initialized.
    """
    # This tests the initialization without actually running the game
    game = Game(window_width=800, window_height=600, 
                grid_width=20, grid_height=15, segment_size=20)
    
    assert game.window_width == 800
    assert game.window_height == 600
    assert game.grid_width == 20
    assert game.grid_height == 15
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    assert game.running is True


def test_game_restart():
    """
    Test the restart functionality of the game.
    """
    game = Game()
    
    # Simulate some game state changes
    game.score = 50
    game.game_over = True
    
    # Call restart
    game.restart_game()
    
    # Check that game state is reset
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    

def test_main_function_import():
    """
    Test that the main function can be imported and exists.
    """
    # Import the main function from Main.py
    from Main import main
    
    # Verify it exists and is callable
    assert callable(main)
    

def test_main_function_execution():
    """
    Test the main function execution with mocked pygame to avoid GUI dependency.
    """
    # Mock pygame to prevent actual window creation
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.time.Clock') as mock_clock:
        
        # Setup mocks
        mock_set_mode.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # Import main function
        from Main import main
        
        # Call main function - this should not raise any exceptions
        result = main()
        
        # Verify it returns success
        assert result == "success"
        
        # Verify pygame was initialized and cleaned up
        mock_init.assert_called_once()
        mock_quit.assert_called_once()