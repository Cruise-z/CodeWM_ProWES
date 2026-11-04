"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the main components can be imported and instantiated correctly.
    
    This test ensures the basic runtime wiring works as expected,
    verifying that all required classes can be imported and initialized.
    """
    # Test that we can import and instantiate the main components
    game = Game()
    assert isinstance(game, Game)
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    
    # Verify that the components are of correct types
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_core_rule_food_generation():
    """
    Test the core rule: food generation works correctly.
    
    This test verifies that the food generation mechanism works as expected,
    checking that new food positions are generated properly.
    """
    # Create a game instance with a small grid for easier testing
    game = Game(grid_width=5, grid_height=5)
    
    # Store the initial food position
    initial_position = game._food.position
    
    # Generate new food
    game._food.generate_food()
    
    # Verify that the food position has changed
    assert game._food.position != initial_position
    
    # Verify that the new position is within the grid bounds
    x, y = game._food.position
    assert 0 <= x < 5
    assert 0 <= y < 5


def test_core_rule_snake_movement():
    """
    Test the core rule: snake movement works correctly.
    
    This test verifies that the snake can move in the expected directions
    and that its segments update accordingly.
    """
    # Create a snake with a known initial position
    initial_segments = [(2, 2), (1, 2), (0, 2)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Store the initial head position
    initial_head = snake.head
    
    # Move the snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify that the head has moved right
    assert snake.head == (3, 2)
    
    # Verify that the segments have shifted correctly
    expected_segments = [(3, 2), (2, 2), (1, 2)]
    assert snake.segments == expected_segments


def test_core_rule_collision_detection():
    """
    Test the core rule: collision detection works correctly.
    
    This test verifies that collision detection works for different scenarios:
    boundary, self-collision, and food consumption.
    """
    # Test boundary collision
    game = Game(grid_width=3, grid_height=3)
    
    # Position snake at the boundary
    game._snake = Snake([(2, 1)])  # Head at right boundary
    
    # Check collision - should detect boundary collision
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "boundary"
    
    # Test self-collision
    game._snake = Snake([(1, 1), (1, 1)])  # Snake with head overlapping body
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "self"
    
    # Test food collision
    game._snake = Snake([(0, 0)])
    game._food = Food(3, 3)
    game._food._position = (0, 0)  # Place food at snake head
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result == "food"


def test_game_run():
    """
    Test that the game can be run without exceptions.
    
    This test ensures the main game execution path works correctly
    and returns the expected status message.
    """
    # Test normal game execution
    game = Game()
    result = game.run_game()
    assert result in ["Game over", "Game completed successfully"]
    

def test_main_function():
    """
    Test the main function's behavior with mocked game execution.
    
    This test verifies that the main function correctly handles
    both successful and failed game executions.
    """
    # Test successful execution
    with patch('python_snake_game.game.Game') as mock_game_class:
        mock_game_instance = mock_game_class.return_value
        mock_game_instance.run_game.return_value = "Game completed successfully"
        
        # Import main after mocking to ensure the mock takes effect
        from Main import main
        
        result = main()
        assert result == "Game completed successfully"
        
        # Verify that the game was instantiated and run
        mock_game_class.assert_called_once()
        mock_game_instance.run_game.assert_called_once()


def test_main_function_error_handling():
    """
    Test the main function's error handling.
    
    This test verifies that the main function correctly handles
    exceptions during game execution.
    """
    # Test exception handling
    with patch('python_snake_game.game.Game') as mock_game_class:
        mock_game_class.side_effect = Exception("Test exception")
        
        # Import main after mocking to ensure the mock takes effect
        from Main import main
        
        result = main()
        assert "Error occurred during game execution" in result