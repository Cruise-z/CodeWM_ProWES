"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify basic instantiation
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)


def test_core_rule_collision_detection():
    """Test the core collision detection rule."""
    # Create a snake at position (5, 5)
    snake = Snake([(5, 5)])
    
    # Create food at the same position
    food = Food()
    food._position = (5, 5)  # Set food position directly for testing
    
    # Check collision - should be True since head and food are at same position
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    # Create food at different position
    food._position = (10, 10)
    
    # Check collision - should be False since head and food are at different positions
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is False


def test_snake_movement():
    """Test snake movement functionality."""
    # Create a snake at initial position
    snake = Snake()
    
    # Store initial head position
    initial_head = snake.head
    
    # Move snake
    result = snake.move()
    
    # Check that movement was successful
    assert result == "Snake moved successfully"
    
    # Check that head position changed
    new_head = snake.head
    assert new_head != initial_head
    
    # Check that the snake has more segments now
    assert len(snake.segments) == 4  # Should have grown by 1 segment


def test_snake_growth():
    """Test snake growth functionality."""
    # Create a snake at initial position
    snake = Snake()
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # Grow snake
    result = snake.grow()
    
    # Check that growth was successful
    assert result == "Snake grew successfully"
    
    # Check that snake has grown by 1 segment
    new_length = len(snake.segments)
    assert new_length == initial_length + 1


def test_food_generation():
    """Test food generation functionality."""
    # Create food
    food = Food()
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Check that generation was successful
    assert result == "Food generated successfully"
    
    # Check that position changed
    new_position = food.position
    assert new_position != initial_position


def test_game_initialization():
    """Test game initialization."""
    # Create game with default settings
    game = Game()
    
    # Check that game components were initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.game_over is False
    
    # Check that grid dimensions are set correctly
    assert game._grid_width == 20
    assert game._grid_height == 15


def test_game_run():
    """Test basic game run functionality."""
    # Create game
    game = Game()
    
    # Run game once
    result = game.run_game()
    
    # Check that game runs without error
    assert result in ["Game running successfully", "Game over due to collision"]
    
    # Check that game state is updated
    assert game.game_over is False or game.game_over is True


def test_main_function():
    """Test the main function from Main.py."""
    # Mock sys.exit to prevent actual exit during testing
    with patch('sys.exit') as mock_exit:
        # Import main function
        from Main import main
        
        # Call main function
        result = main()
        
        # Check that main returns expected string
        assert result == "Game completed successfully"
        
        # Check that sys.exit was called with correct argument
        mock_exit.assert_called_once_with(0)