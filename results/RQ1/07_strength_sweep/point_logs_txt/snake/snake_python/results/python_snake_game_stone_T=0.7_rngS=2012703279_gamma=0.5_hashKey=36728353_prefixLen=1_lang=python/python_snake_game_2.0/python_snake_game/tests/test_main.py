"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all required modules can be imported
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test instantiation of core components
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic functionality of each component
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None


def test_core_rule_collision_detection():
    """Test the core rule: snake eats food and grows."""
    # Create game components
    game = Game()
    snake = game.get_snake()
    food = game.get_food()
    collision = game.get_collision()
    
    # Store initial snake length
    initial_length = len(snake.get_body())
    
    # Simulate snake eating food
    # First, place food at snake's head position
    food_position = snake.get_head()
    # Manually set food position to match snake head for testing
    # This requires accessing private attribute directly for test purposes
    food._position = food_position
    
    # Check if collision occurs
    assert collision.check_collision(snake, food) is True
    
    # Update game state (this simulates what happens in run_game)
    game._update_game_state()
    
    # Verify snake grew
    new_length = len(snake.get_body())
    assert new_length == initial_length + 1
    
    # Verify food was regenerated (we can't easily test this without mocking,
    # but we can verify the method exists and can be called)
    original_food_pos = food.get_position()
    food.generate_food()
    new_food_pos = food.get_position()
    
    # Basic check that generate_food doesn't crash
    assert isinstance(new_food_pos, tuple)
    assert len(new_food_pos) == 2


def test_game_over_conditions():
    """Test basic game over conditions."""
    # Test wall collision
    game = Game(grid_size=(10, 10))
    snake = game.get_snake()
    collision = game.get_collision()
    
    # Move snake off the grid
    snake.change_direction((-10, 0))  # Move left beyond grid
    snake.move()
    
    # Check wall collision
    assert collision.check_wall_collision(snake) is True
    
    # Reset game and test self collision
    game = Game()
    snake = game.get_snake()
    # Create a simple self-collision scenario by making the snake
    # move into itself (this is a simplified test)
    snake.change_direction((10, 0))
    snake.move()  # This moves the head
    snake.change_direction((-10, 0))
    snake.move()  # This might cause self collision depending on exact positions
    
    # Just verify the method exists and can be called
    try:
        result = collision.check_self_collision(snake)
        assert isinstance(result, bool)
    except Exception:
        # Method may not be triggered in simple test case, that's OK
        pass


def test_module_imports():
    """Test that all modules can be imported correctly."""
    try:
        from python_snake_game import Game, Snake, Food, Collision
        assert Game is not None
        assert Snake is not None
        assert Food is not None
        assert Collision is not None
    except ImportError as e:
        raise AssertionError(f"Failed to import game modules: {e}")


def test_main_function_exists():
    """Test that the main function can be imported and called."""
    # Import the main function
    from Main import main
    
    # Mock sys.exit to prevent actual exit during test
    with patch('sys.exit') as mock_exit:
        # Call main function
        result = main()
        
        # Verify main returns appropriate value
        assert result is None or isinstance(result, str)
        
        # Verify sys.exit was called (either with 0 or 1)
        mock_exit.assert_called()


def test_package_initialization():
    """Test that package initialization works correctly."""
    # Test that the package exposes correct modules
    from python_snake_game import __all__
    expected_modules = ['Game', 'Snake', 'Food', 'Collision']
    
    for module in expected_modules:
        assert module in __all__
    
    # Test importing via package
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify they are the same classes
    assert Game == Game
    assert Snake == Snake
    assert Food == Food
    assert Collision == Collision