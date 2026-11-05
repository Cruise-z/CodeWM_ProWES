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


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision_detector')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert len(snake.segments) > 0


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(20, 15)
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    collision = Collision(20, 15)
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_game_run_method():
    """Test the basic run_game method execution."""
    game = Game()
    result = game.run_game()
    assert result in ["Game over", "Game completed successfully"]


def test_snake_movement():
    """Test that the snake can move properly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    initial_segments = snake.segments[:]
    
    snake.move()
    new_segments = snake.segments[:]
    
    # Check that the snake moved correctly
    assert len(new_segments) == len(initial_segments)
    assert new_segments[0] == (6, 5)  # Head should have moved right
    assert new_segments[1] == (5, 5)  # Second segment should follow head
    assert new_segments[2] == (4, 5)  # Third segment should follow second


def test_snake_growth():
    """Test that the snake can grow properly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    initial_length = len(snake.segments)
    
    snake.grow()
    new_length = len(snake.segments)
    
    # Check that the snake grew by one segment
    assert new_length == initial_length + 1
    assert snake.segments[-1] == (3, 5)  # New segment should be at tail


def test_food_generation():
    """Test that food can be generated at new positions."""
    food = Food(20, 15)
    initial_position = food.position
    
    food.generate_food()
    new_position = food.position
    
    # Check that the food position changed
    assert new_position != initial_position


def test_collision_detection():
    """Test collision detection functionality."""
    # Create a simple scenario
    snake = Snake([(5, 5)])
    food = Food(20, 15)
    food._position = (5, 5)  # Place food at snake head
    
    collision = Collision(20, 15)
    
    # Test food collision
    result = collision.check_collision(snake, food)
    assert result == "food"
    
    # Test boundary collision (snake at edge)
    snake_boundary = Snake([(0, 5)])  # At left boundary
    result = collision.check_collision(snake_boundary, food)
    assert result == "boundary"
    
    # Test self collision (snake colliding with itself)
    snake_self = Snake([(5, 5), (5, 5)])  # Head overlapping with body
    result = collision.check_collision(snake_self, food)
    assert result == "self"


def test_main_function_runtime_wiring():
    """Test the main function runtime wiring."""
    # Mock sys.exit to prevent actual exit
    with patch('sys.exit') as mock_exit:
        # Mock the game run method to return a specific result
        with patch('python_snake_game.game.Game.run_game') as mock_run:
            mock_run.return_value = "Game completed successfully"
            
            # Import and run main function
            from Main import main
            result = main()
            
            # Verify the result
            assert result == "Game completed successfully"
            mock_exit.assert_called_once_with(0)
            
            # Reset mock for next test
            mock_exit.reset_mock()
            
            # Test failure case
            mock_run.return_value = "Error occurred during game execution: Test error"
            result = main()
            assert result == "Error occurred during game execution: Test error"
            mock_exit.assert_called_once_with(1)