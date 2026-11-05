"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
"""

import sys
from unittest.mock import patch

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that we can create instances of all core classes
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that the instances are created correctly
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test basic functionality of each component
    # Test snake movement
    initial_segments = snake.segments
    snake.move((1, 0))
    assert snake.segments != initial_segments
    
    # Test food generation
    initial_position = food.position
    food.generate_food()
    assert food.position != initial_position
    
    # Test collision detection (simple case)
    # Create a snake at position (0, 0) and food at (0, 0) - they should collide
    test_snake = Snake([(0, 0)])
    test_food = Food()
    test_food._position = (0, 0)  # Set food position directly for testing
    
    collision_check = Collision()
    assert collision_check.check_collision(test_snake, test_food) is True


def test_core_rule():
    """Test one small core rule: snake movement direction change."""
    # Create a snake and test direction change
    snake = Snake()
    
    # Initial direction should be right (1, 0)
    assert snake.get_direction() == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.get_direction() == (0, -1)
    
    # Try to change to opposite direction (should not work)
    result = snake.change_direction((0, 1))
    assert result == "Invalid direction change (cannot turn 180 degrees)"
    # Direction should remain unchanged
    assert snake.get_direction() == (0, -1)
    
    # Change to down direction (valid)
    result = snake.change_direction((0, 1))
    assert result == "Direction changed successfully"
    assert snake.get_direction() == (0, 1)


def test_game_initialization():
    """Test that the game initializes correctly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    assert game._game_over is False
    
    # Check that grid dimensions are set correctly
    assert game._grid_width == 20
    assert game._grid_height == 15


def test_game_state():
    """Test getting game state."""
    game = Game()
    state = game.get_game_state()
    
    # Verify state dictionary structure
    assert "snake_segments" in state
    assert "food_position" in state
    assert "game_over" in state
    
    # Verify types
    assert isinstance(state["snake_segments"], list)
    assert isinstance(state["food_position"], tuple)
    assert isinstance(state["game_over"], bool)


def test_game_reset():
    """Test resetting the game."""
    game = Game()
    
    # Modify game state to ensure reset works
    game._game_over = True
    game._snake._segments = [(10, 10)]
    
    # Reset the game
    result = game.reset_game()
    
    # Verify reset was successful
    assert result == "Game reset successfully"
    assert game._game_over is False
    assert game._snake.segments != [(10, 10)]


def test_main_function():
    """Test the main function from Main.py."""
    # Mock sys.exit to prevent actual exit
    with patch('sys.exit') as mock_exit:
        # Import main function
        from Main import main
        
        # Call main function
        result = main()
        
        # Verify result
        assert result == "Game completed successfully"
        
        # Verify sys.exit was called with correct argument
        mock_exit.assert_called_once_with(0)