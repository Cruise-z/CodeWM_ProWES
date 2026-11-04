"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
"""

import sys
from unittest.mock import patch

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the basic runtime wiring works correctly.
    
    This test ensures that the main components can be imported and instantiated
    without errors, verifying the basic structure of the application.
    """
    # Test that all required classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')
    
    # Verify that the snake and food were created correctly
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    
    # Verify initial game state
    assert game._game_over is False


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between snake and food.
    
    This test verifies that the collision detection logic works correctly
    for the case when the snake's head is at the same position as the food.
    """
    # Create a snake at position (5, 5)
    snake = Snake([(5, 5)])
    
    # Create food at the same position
    food = Food()
    food._position = (5, 5)
    
    # Check if collision occurs
    result = Collision.check_collision(snake, food)
    
    # Verify that collision was detected
    assert result is True
    
    # Create a snake at a different position
    snake2 = Snake([(5, 5)])
    
    # Create food at a different position
    food2 = Food()
    food2._position = (10, 10)
    
    # Check if collision occurs
    result2 = Collision.check_collision(snake2, food2)
    
    # Verify that no collision occurred
    assert result2 is False


def test_game_initialization():
    """
    Test that the game initializes correctly with default parameters.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify default grid dimensions
    assert game._grid_width == 20
    assert game._grid_height == 15
    
    # Verify that snake and food are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    
    # Verify initial game state
    assert game._game_over is False


def test_snake_movement():
    """
    Test basic snake movement functionality.
    """
    # Create a snake with initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    result = snake.move()
    
    # Verify move was successful
    assert result == "Snake moved successfully"
    
    # Verify head position changed correctly
    new_head = snake.head
    assert new_head == (6, 5)  # Should have moved right
    
    # Verify segments were updated
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_food_generation():
    """
    Test food generation functionality.
    """
    # Create food instance
    food = Food()
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation was successful
    assert result == "Food generated successfully"
    
    # Verify new position is different (this might fail occasionally due to randomness,
    # but it's a good sanity check)
    new_position = food.position
    # Just verify it's still a valid position within the grid
    assert 0 <= new_position[0] < 20
    assert 0 <= new_position[1] < 15


def test_boundary_collision():
    """
    Test boundary collision detection.
    """
    # Create a snake at boundary position
    snake = Snake([(0, 5)])  # Head at left boundary
    
    # Check boundary collision
    result = Collision.check_boundary_collision(snake)
    
    # Verify collision detected
    assert result is True
    
    # Create a snake within bounds
    snake2 = Snake([(10, 10)])
    
    # Check boundary collision
    result2 = Collision.check_boundary_collision(snake2)
    
    # Verify no collision
    assert result2 is False


def test_self_collision():
    """
    Test self-collision detection.
    """
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (4, 5), (3, 5), (5, 5)])  # Head collides with segment
    
    # Check self collision
    result = Collision.check_self_collision(snake)
    
    # Verify collision detected
    assert result is True
    
    # Create a snake that doesn't collide with itself
    snake2 = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Check self collision
    result2 = Collision.check_self_collision(snake2)
    
    # Verify no collision
    assert result2 is False