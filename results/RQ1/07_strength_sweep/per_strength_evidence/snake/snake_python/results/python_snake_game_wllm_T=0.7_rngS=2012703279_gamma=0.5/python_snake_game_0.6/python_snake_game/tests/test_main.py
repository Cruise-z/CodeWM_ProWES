"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the runtime entry point can be imported and executed without errors.
    
    This test ensures that the basic module imports work correctly and that
    the main game components can be instantiated.
    """
    # Test that we can import and instantiate the main components
    game = Game()
    assert isinstance(game, Game)
    
    # Test that snake and food are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    
    # Test that game state is properly initialized
    assert not game.game_over


def test_core_rule_collision_detection():
    """
    Test one small core rule: collision detection between snake and food.
    
    This test specifically checks the collision detection functionality
    to ensure that when the snake's head is at the same position as the food,
    a collision is properly detected.
    """
    # Create a game instance
    game = Game()
    
    # Place food at a known position
    game.food._position = (5, 5)
    
    # Move snake head to the same position as food
    game.snake._segments = [(5, 5)] + [(4, 5), (3, 5)]
    
    # Check collision - should detect food collision
    collision_detected = Collision.check_collision(
        game.snake, game.food, game._grid_width, game._grid_height
    )
    
    assert collision_detected is True
    
    # Verify that the snake head matches food position
    assert game.snake.head == game.food.position


def test_core_rule_self_collision():
    """
    Test another core rule: self-collision detection.
    
    This test ensures that when the snake's head collides with any part of its body,
    a self-collision is properly detected.
    """
    # Create a game instance
    game = Game()
    
    # Position snake so head collides with body
    game.snake._segments = [(5, 5), (4, 5), (5, 5), (3, 5)]
    
    # Check self collision - should detect collision
    self_collision = Collision.check_self_collision(game.snake)
    
    assert self_collision is True


def test_core_rule_boundary_collision():
    """
    Test boundary collision detection.
    
    This test ensures that when the snake's head moves outside the game grid,
    a boundary collision is properly detected.
    """
    # Create a game instance with small grid
    game = Game(grid_width=10, grid_height=10)
    
    # Position snake head outside grid boundaries
    game.snake._segments = [(-1, 5)]
    
    # Check boundary collision - should detect collision
    boundary_collision = Collision.check_boundary_collision(
        game.snake, game._grid_width, game._grid_height
    )
    
    assert boundary_collision is True


def test_game_flow_basic():
    """
    Test basic game flow operations.
    
    This test verifies that the game can execute basic operations without errors.
    """
    # Create a game instance
    game = Game()
    
    # Test that we can call run_game without exceptions
    result = game.run_game()
    
    # Should return a string status message
    assert isinstance(result, str)
    
    # Should not raise any exceptions during execution
    assert "Error" not in result