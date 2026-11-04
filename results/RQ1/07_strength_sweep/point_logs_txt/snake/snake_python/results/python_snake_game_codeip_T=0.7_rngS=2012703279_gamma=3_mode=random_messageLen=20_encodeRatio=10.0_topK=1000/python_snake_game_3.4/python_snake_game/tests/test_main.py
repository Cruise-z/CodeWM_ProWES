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


def test_runtime_wiring() -> None:
    """
    Test that the main components can be instantiated and wired together correctly.
    
    This test ensures that all core components can be imported and instantiated
    without errors, verifying the basic runtime wiring of the system.
    """
    # Test that all classes can be imported and instantiated
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify that instances were created successfully
    assert game is not None
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify that the game has the expected attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision_detector')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_core_rule_food_consumption() -> None:
    """
    Test the core rule: snake eats food and grows.
    
    This test verifies that when the snake head occupies the same position
    as the food, the snake grows and new food is generated.
    """
    # Create a game with a small grid for easier testing
    game = Game(grid_size=(5, 5), initial_snake_position=(2, 2))
    
    # Place food at the snake's head position
    game._food.set_position((2, 2))
    
    # Store initial snake length
    initial_length = len(game._snake.get_body_positions())
    
    # Simulate the game update state (which includes collision detection)
    game._update_game_state()
    
    # After eating food, snake should have grown
    final_length = len(game._snake.get_body_positions())
    
    # Verify snake grew by one segment
    assert final_length == initial_length + 1
    
    # Verify that new food was generated (position should be different)
    new_food_position = game._food.get_position()
    assert new_food_position != (2, 2)


def test_core_rule_self_collision() -> None:
    """
    Test the core rule: snake collides with itself.
    
    This test verifies that when the snake's head collides with its own body,
    the game ends properly.
    """
    # Create a snake with a body that will cause self-collision
    snake = Snake()
    
    # Manually create a scenario where snake head will collide with body
    # We'll directly manipulate the snake body to simulate this
    snake._body = [(5, 5), (4, 5), (3, 5), (2, 5), (1, 5), (0, 5), (0, 4)]
    snake._direction = (1, 0)  # Moving right
    
    # Move snake to make head hit body
    snake.move()  # Head moves to (6, 5)
    snake.move()  # Head moves to (7, 5)
    snake.move()  # Head moves to (8, 5)
    
    # Now create a collision detector
    collision = Collision()
    
    # Create a mock food object that won't interfere
    food = Food()
    
    # Check collision - should detect self-collision
    result = collision.check_collision(snake, food)
    
    # Verify that self-collision is detected
    assert result == "self"


def test_core_rule_boundary_collision() -> None:
    """
    Test the core rule: snake hits boundary.
    
    This test verifies that when the snake head moves outside the grid boundaries,
    the game ends properly.
    """
    # Create a snake near the boundary
    snake = Snake()
    
    # Position snake at boundary
    snake._body = [(0, 0)]
    snake._direction = (-1, 0)  # Moving left
    
    # Create a collision detector
    collision = Collision(grid_size=(5, 5))
    
    # Create a mock food object
    food = Food()
    
    # Move snake beyond boundary
    snake.move()
    
    # Check collision - should detect boundary collision
    result = collision.check_collision(snake, food)
    
    # Verify that boundary collision is detected
    assert result == "boundary"


def test_game_reset_functionality() -> None:
    """
    Test that the game can be reset to its initial state.
    
    This test ensures that the reset functionality works correctly,
    restoring the game to its initial conditions.
    """
    # Create a game
    game = Game()
    
    # Modify some game state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    game.reset_game()
    
    # Verify that game state was reset
    assert game._score == 0
    assert game._game_over is False
    
    # Verify that snake and food are in initial state
    snake_positions = game._snake.get_body_positions()
    assert snake_positions == [(10, 10)]  # Default initial position
    
    # Verify that food was regenerated
    food_position = game._food.get_position()
    assert isinstance(food_position, tuple)
    assert len(food_position) == 2


if __name__ == "__main__":
    # Run all tests
    test_runtime_wiring()
    test_core_rule_food_consumption()
    test_core_rule_self_collision()
    test_core_rule_boundary_collision()
    test_game_reset_functionality()
    print("All tests passed!")