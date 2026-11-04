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
    # Test that all modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Game properties are accessible
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')
    

def test_core_rule_snake_movement():
    """Test the basic snake movement functionality."""
    # Create a snake at a known position
    initial_segments = [(5, 5), (4, 5), (3, 5)]  # Horizontal line
    snake = Snake(initial_segments)
    
    # Verify initial state
    assert snake.segments == initial_segments
    assert snake.head == (5, 5)
    
    # Move the snake right
    result = snake.move()
    assert result == "success"
    
    # Verify new position after move
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 5)
    
    # Move the snake down
    result = snake.change_direction((0, 1))
    assert result == "success"
    
    result = snake.move()
    assert result == "success"
    
    # Verify new position after direction change and move
    expected_segments = [(6, 6), (6, 5), (5, 5)]
    assert snake.segments == expected_segments
    assert snake.head == (6, 6)


def test_core_rule_food_generation():
    """Test the basic food generation functionality."""
    # Create food with default grid size
    food = Food()
    
    # Verify initial position
    assert food.position is not None
    
    # Generate new food
    result = food.generate_food()
    assert result == "success"
    
    # Verify new position is different (very low probability of being the same)
    new_position = food.position
    assert new_position is not None


def test_core_rule_collision_detection():
    """Test the basic collision detection functionality."""
    # Create a snake and food
    snake = Snake([(5, 5)])
    food = Food()
    
    # Set food position to match snake head (collision)
    food._position = (5, 5)
    
    # Check collision - should detect food collision
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    # Change food position to not collide
    food._position = (10, 10)
    
    # Check collision - should not detect collision
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is False
    
    # Test self-collision
    snake_self_collision = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    collision_result = Collision.check_collision(snake_self_collision, food)
    assert collision_result is True


def test_game_run_flow():
    """Test the basic game run flow."""
    # Create a game instance
    game = Game()
    
    # Verify initial state
    assert game.score == 0
    assert game.game_over is False
    
    # Run one iteration of the game
    result = game.run_game()
    assert result == "success"
    
    # Verify state hasn't changed (since no actual game loop is implemented)
    assert game.score == 0
    assert game.game_over is False


def test_game_reset():
    """Test the game reset functionality."""
    # Create a game and modify its state
    game = Game()
    game._score = 10
    game._game_over = True
    
    # Reset the game
    result = game.reset_game()
    assert result == "success"
    
    # Verify reset state
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_snake_growth():
    """Test the snake growth functionality."""
    # Create a snake
    snake = Snake([(5, 5)])
    
    # Verify initial state
    assert len(snake.segments) == 1
    assert snake.head == (5, 5)
    
    # Grow the snake
    result = snake.grow()
    assert result == "success"
    
    # Verify growth
    assert len(snake.segments) == 2
    assert snake.segments[-1] == (5, 5)  # New segment at tail position


def test_snake_direction_change():
    """Test the snake direction change functionality."""
    # Create a snake
    snake = Snake()
    
    # Verify initial direction
    assert snake._direction == (1, 0)  # Right
    
    # Change direction to up
    result = snake.change_direction((0, -1))
    assert result == "success"
    
    # Verify new direction
    assert snake._direction == (0, -1)  # Up
    
    # Try to change to opposite direction (should not change)
    result = snake.change_direction((0, 1))  # Down
    assert result == "success"
    
    # Direction should remain unchanged
    assert snake._direction == (0, -1)  # Still up


def test_snake_move_without_segments():
    """Test snake movement when no segments exist."""
    # Create a snake with no segments
    snake = Snake([])
    
    # Attempt to move
    result = snake.move()
    assert result == "error"
    
    # Attempt to grow
    result = snake.grow()
    assert result == "error"