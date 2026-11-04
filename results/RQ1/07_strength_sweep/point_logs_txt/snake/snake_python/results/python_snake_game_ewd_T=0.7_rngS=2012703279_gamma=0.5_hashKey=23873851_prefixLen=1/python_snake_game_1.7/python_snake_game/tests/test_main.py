"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and one small core rule
are working correctly according to the project's design.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """
    Test that the runtime entry point can be imported and initialized.
    
    This verifies basic module imports and the ability to create a Game instance.
    """
    # Test that we can import and instantiate the Game class
    game = Game()
    
    # Verify the game has the expected attributes
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_running')
    
    # Verify default values
    assert game._grid_width == 20
    assert game._grid_height == 15
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_core_rule_food_eaten():
    """
    Test the core rule: snake eats food and grows.
    
    This tests the collision detection and food consumption logic.
    """
    # Create a game with a known setup
    game = Game(grid_width=10, grid_height=10)
    
    # Manually set the food position to a known location
    game._food._position = (5, 5)
    
    # Place snake head at the same position as food
    game._snake._segments = [(5, 5), (4, 5), (3, 5)]
    
    # Verify initial conditions
    assert game._snake.segments[0] == game._food.position
    
    # Check that food is eaten (this should trigger growth)
    food_eaten = Collision.check_food_eaten(game._snake, game._food)
    assert food_eaten is True
    
    # Store initial snake length
    initial_length = len(game._snake.segments)
    
    # Simulate the update game state (which includes eating food)
    # We manually call the logic that happens during game update
    game._snake.move()
    collisions = Collision.check_collision(
        game._snake, 
        game._food, 
        game._grid_width, 
        game._grid_height
    )
    
    # Verify food collision happened
    assert collisions["food_collision"] is True
    
    # After eating, snake should have grown
    assert len(game._snake.segments) == initial_length + 1
    
    # Food should be regenerated
    assert game._food.position != (5, 5)


def test_core_rule_wall_collision():
    """
    Test the core rule: snake collides with wall and game ends.
    
    This tests wall collision detection logic.
    """
    # Create a game with small grid to easily test wall collision
    game = Game(grid_width=5, grid_height=5)
    
    # Position snake head at wall boundary
    game._snake._segments = [(0, 2), (1, 2), (2, 2)]
    
    # Try to move left (would cause wall collision)
    game._snake.change_direction((-1, 0))
    game._snake.move()
    
    # Check collision
    collisions = Collision.check_collision(
        game._snake, 
        game._food, 
        game._grid_width, 
        game._grid_height
    )
    
    # Verify wall collision occurred
    assert collisions["wall_collision"] is True
    
    # Verify game over condition
    game_over = Collision.check_game_over(
        game._snake, 
        game._food, 
        game._grid_width, 
        game._grid_height
    )
    assert game_over is True


def test_core_rule_body_collision():
    """
    Test the core rule: snake collides with its own body and game ends.
    
    This tests body collision detection logic.
    """
    # Create a game
    game = Game()
    
    # Position snake so head collides with body
    # Head at (5,5), body at (5,4), (5,3) - then move head to (5,4) which is body
    game._snake._segments = [(5, 5), (5, 4), (5, 3)]
    
    # Move snake head to body position (causing collision)
    game._snake.change_direction((0, -1))  # Move up
    game._snake.move()
    
    # Check collision
    collisions = Collision.check_collision(
        game._snake, 
        game._food, 
        game._grid_width, 
        game._grid_height
    )
    
    # Verify body collision occurred
    assert collisions["head_collision"] is True
    
    # Verify game over condition
    game_over = Collision.check_game_over(
        game._snake, 
        game._food, 
        game._grid_width, 
        game._grid_height
    )
    assert game_over is True


def test_snake_movement():
    """
    Test that snake moves in the correct direction.
    """
    # Create a snake at known position
    snake = Snake([(3, 3)])
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Check that head moved right
    assert snake.head == (initial_head[0] + 1, initial_head[1])


def test_food_generation():
    """
    Test that food generates at a valid position within grid.
    """
    # Create food in a small grid
    food = Food(5, 5)
    
    # Check that position is within bounds
    pos = food.position
    assert 0 <= pos[0] < 5
    assert 0 <= pos[1] < 5
    
    # Generate new food
    old_pos = food.position
    food.generate_food()
    
    # New position should be different (may be same sometimes, but very unlikely)
    new_pos = food.position
    assert 0 <= new_pos[0] < 5
    assert 0 <= new_pos[1] < 5


def test_game_reset():
    """
    Test that game can be reset properly.
    """
    # Create a game
    game = Game(grid_width=10, grid_height=10)
    
    # Modify game state
    game._snake._segments = [(0, 0), (1, 0), (2, 0)]
    game._food._position = (5, 5)
    
    # Store original state
    original_snake_segments = game._snake.segments[:]
    original_food_pos = game._food.position
    
    # Reset game
    game.reset_game()
    
    # Check that state was reset
    assert game._snake.segments != original_snake_segments
    assert game._food.position != original_food_pos
    
    # Check default initial state
    assert game._snake.segments == [(5, 5), (4, 5), (3, 5)]
    assert game._snake._direction == (1, 0)  # Default direction is right