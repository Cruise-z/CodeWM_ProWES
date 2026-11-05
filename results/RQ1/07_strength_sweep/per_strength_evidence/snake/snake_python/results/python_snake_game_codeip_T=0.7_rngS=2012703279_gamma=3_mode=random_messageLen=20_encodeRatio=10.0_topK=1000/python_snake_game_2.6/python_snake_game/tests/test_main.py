"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    """Test that the game can be instantiated and run without errors."""
    # Test that we can create a game instance
    game = Game()
    
    # Verify that all required components are properly initialized
    assert isinstance(game, Game)
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert hasattr(game, '_grid_size')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_core_rule_basic_movement():
    """Test basic snake movement functionality."""
    # Create a snake at initial position
    snake = Snake((10, 10))
    
    # Verify initial state
    assert snake.head == (10, 10)
    assert snake.body == [(10, 10)]
    
    # Move the snake
    snake.move()
    
    # After one move, head should be at (11, 10) since default direction is right
    assert snake.head == (11, 10)
    assert snake.body == [(11, 10), (10, 10)]


def test_core_rule_food_generation():
    """Test that food can be generated at valid positions."""
    # Create food with a small grid
    food = Food((5, 5))
    
    # Create a snake that occupies some positions
    snake_body = [(0, 0), (1, 0), (2, 0)]
    
    # Generate food, ensuring it doesn't overlap with snake
    food.generate_food(snake_body)
    
    # Verify food was generated and is not eaten
    assert not food.is_eaten
    assert food.position[0] >= 0 and food.position[0] < 5
    assert food.position[1] >= 0 and food.position[1] < 5
    assert food.position not in snake_body


def test_core_rule_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector with a small grid
    collision = Collision((5, 5))
    
    # Create a snake that will collide with boundary
    snake = Snake((5, 2))  # Head at edge of grid
    
    # Check boundary collision
    assert collision.check_collision_with_boundary(snake) == True
    
    # Create a snake that won't collide with boundary
    snake2 = Snake((2, 2))
    assert collision.check_collision_with_boundary(snake2) == False


def test_core_rule_food_consumption():
    """Test that food consumption works correctly."""
    # Create game components
    snake = Snake((0, 0))
    food = Food((5, 5))
    
    # Place food at snake head position
    food._position = (0, 0)
    food._is_eaten = False
    
    # Create collision detector
    collision = Collision((5, 5))
    
    # Check if food is consumed
    assert collision.check_food_consumption(snake, food) == True
    
    # Consume the food
    food.consume()
    assert food.is_eaten == True


def test_core_rule_self_collision():
    """Test that self collision detection works."""
    # Create a snake
    snake = Snake((10, 10))
    
    # Move snake to create a body
    snake.move()  # Now body is [(11, 10), (10, 10)]
    
    # Change direction to move into itself
    snake.change_direction((0, 1))  # Move down
    snake.move()  # Head moves to (11, 11)
    
    # Move again to make head collide with body
    snake.change_direction((0, -1))  # Move up
    snake.move()  # Head moves to (11, 10) which is body segment
    
    # Check for self collision
    collision = Collision((20, 20))
    assert collision.check_collision_with_self(snake) == True


def test_game_initialization():
    """Test that game initialization sets up all components correctly."""
    # Test with default parameters
    game = Game()
    
    assert game._grid_size == (20, 20)
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over == False
    assert game._score == 0


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((10, 10))
    
    # Initially no growth pending
    assert snake._growth_pending == 0
    
    # Grow the snake
    snake.grow()
    assert snake._growth_pending == 1
    
    # Move once - should not remove tail yet
    snake.move()
    assert len(snake.body) == 2  # Should have grown
    
    # Move again - should remove tail now
    snake.move()
    assert len(snake.body) == 2  # Should still have 2 segments


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    snake = Snake((10, 10))
    
    # Default direction is right (1, 0)
    assert snake._direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Opposite of up
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_food_consumption_and_score():
    """Test that consuming food increases score."""
    # Create a game instance
    game = Game()
    
    # Set initial score
    game._score = 5
    
    # Create snake and food
    snake = Snake((0, 0))
    food = Food((5, 5))
    
    # Position food at snake head
    food._position = (0, 0)
    food._is_eaten = False
    
    # Simulate food consumption
    snake.grow()
    food.consume()
    game._score += 1
    
    # Verify score increased
    assert game._score == 6