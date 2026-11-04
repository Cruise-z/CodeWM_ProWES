"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main components can be imported and instantiated."""
    # Test that all required classes can be imported and instantiated
    game = Game()
    assert isinstance(game, Game)
    
    snake = Snake()
    assert isinstance(snake, Snake)
    
    food = Food()
    assert isinstance(food, Food)
    
    collision = Collision()
    assert isinstance(collision, Collision)


def test_core_rule_movement():
    """Test a small core rule: snake movement and boundary collision."""
    # Create a game with small bounds for easier testing
    game = Game(width=5, height=5)
    
    # Test initial state
    assert game.score == 0
    assert len(game._snake.body) == 1  # Snake starts with one segment
    assert game._snake.head == (10, 10)  # Default initial position
    
    # Test movement that would cause boundary collision
    # Move left from (10, 10) should go to (9, 10)
    game._snake.change_direction("LEFT")
    assert game._snake._direction == "LEFT"
    
    # Move snake and verify it moved correctly
    success = game._snake.move((5, 5))
    assert success == True  # Should succeed since we're within bounds
    
    # Change direction to UP and test boundary collision
    game._snake.change_direction("UP")
    success = game._snake.move((5, 5))
    assert success == False  # Should fail due to boundary collision


def test_food_generation():
    """Test food generation and eating logic."""
    game = Game(width=10, height=10)
    
    # Store original food position
    original_position = game._food.position
    
    # Simulate eating the food
    game._snake.grow()
    game._score += 10
    game._food.generate_food()
    
    # Verify food was regenerated
    assert game._food.position != original_position
    
    # Verify snake grew
    assert len(game._snake.body) == 2


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision()
    
    # Test collision with body
    body = [(1, 1), (2, 1), (3, 1)]
    position = (2, 1)
    assert collision.check_collision(position, body) == True
    
    # Test no collision
    position = (4, 1)
    assert collision.check_collision(position, body) == False


def test_game_over_condition():
    """Test that game over condition is properly set."""
    game = Game(width=5, height=5)
    
    # Move snake into a wall to trigger game over
    game._snake.change_direction("UP")
    game._snake.move((5, 5))
    
    # The game should be over now
    assert game._game_over == True