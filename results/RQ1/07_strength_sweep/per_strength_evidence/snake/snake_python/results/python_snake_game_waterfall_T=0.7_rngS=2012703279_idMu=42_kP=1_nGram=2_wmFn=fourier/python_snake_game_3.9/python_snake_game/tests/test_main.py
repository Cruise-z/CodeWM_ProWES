"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import sys
from unittest.mock import patch, MagicMock
from typing import Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring() -> None:
    """
    Test that the main components can be imported and instantiated correctly.
    
    This test verifies basic runtime wiring by ensuring all core components
    can be imported and initialized without errors.
    """
    # Test that we can import and instantiate the main components
    game = Game()
    assert isinstance(game, Game)
    
    # Test that game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify default values
    assert game._grid_size == (20, 20)
    assert game._game_speed == 10
    assert not game._game_over
    assert game._score == 0


def test_core_rule_simple_movement() -> None:
    """
    Test a simple core rule: snake movement.
    
    This test focuses on the fundamental behavior of snake movement
    to validate core domain logic.
    """
    # Create a snake at position (5, 5) moving right
    snake = Snake(initial_position=(5, 5), initial_direction=(1, 0))
    
    # Check initial state
    assert snake.head == (5, 5)
    assert snake.direction == (1, 0)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (6, 5)
    assert snake.head == (6, 5)
    assert len(snake.segments) == 1  # No growth yet
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Move again
    snake.move()
    
    # Head should now be at (6, 4)
    assert snake.head == (6, 4)
    assert len(snake.segments) == 1


def test_food_generation() -> None:
    """
    Test food generation logic.
    
    This test ensures food can be generated and placed correctly
    without overlapping with snake segments.
    """
    # Create a snake
    snake = Snake(initial_position=(10, 10), initial_direction=(1, 0))
    
    # Create food
    food = Food(grid_size=(20, 20))
    
    # Generate food away from snake
    food.generate_food(snake.segments)
    
    # Check that food position is valid and not on snake
    assert 0 <= food.position.x < 20
    assert 0 <= food.position.y < 20
    assert food.position not in snake.segments


def test_collision_detection() -> None:
    """
    Test basic collision detection.
    
    This test ensures that collision logic works for simple cases
    like self-collision and boundary collision.
    """
    # Test self collision - create a snake that will collide with itself
    snake = Snake(initial_position=(10, 10), initial_direction=(1, 0))
    
    # Move the snake twice to create a situation where head might collide
    snake.move()
    snake.move()
    
    # Check collision with self (should be false initially)
    collision_detector = Collision(grid_size=(20, 20))
    result = collision_detector.check_collision(snake, Food())
    assert not result
    
    # Test boundary collision - create snake at boundary
    boundary_snake = Snake(initial_position=(0, 10), initial_direction=(-1, 0))
    
    # Move it to hit boundary
    boundary_snake.move()
    
    # Check boundary collision
    boundary_result = collision_detector.check_boundary_collision(boundary_snake)
    assert boundary_result


def test_score_and_growing() -> None:
    """
    Test that snake grows and score increases when eating food.
    """
    # Create game
    game = Game(grid_size=(20, 20), initial_snake_position=(10, 10))
    
    # Check initial state
    assert game.score == 0
    initial_length = len(game._snake.segments)
    
    # Simulate food collision (manually)
    # Make food appear at snake head position
    game._food._position = game._snake.head
    
    # Check if collision occurs
    food_collision = game._collision.check_food_collision(game._snake, game._food)
    assert food_collision
    
    # Grow snake
    game._snake.grow()
    
    # Score should increase
    assert game._score == 1
    
    # Snake should grow
    new_length = len(game._snake.segments)
    assert new_length == initial_length + 1


def test_game_state_properties() -> None:
    """
    Test that game state properties work correctly.
    """
    game = Game()
    
    # Check initial game state
    assert not game.game_over
    assert game.score == 0
    
    # Set game over manually
    game._game_over = True
    assert game.game_over
    
    # Reset game over
    game._game_over = False
    assert not game.game_over