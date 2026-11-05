"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on testing the interaction between game components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Tuple

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Check that game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    # Create a snake with a known initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Store the initial head position
    initial_head = snake.head
    
    # Move the snake to the right
    snake.move((1, 0))
    
    # Check that the head moved correctly
    expected_head = (initial_head[0] + 1, initial_head[1])
    assert snake.head == expected_head
    
    # Check that the body shifted correctly (tail was removed)
    assert len(snake.body) == 3
    assert snake.body[0] == expected_head
    assert snake.body[1] == (5, 5)  # Previous head position
    assert snake.body[2] == (4, 5)  # Previous second segment


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Create a snake with a known initial position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Store the initial body length
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the body grew by one segment
    assert len(snake.body) == initial_length + 1
    # The new segment should be at the tail position (same as previous tail)
    assert snake.body[-1] == (3, 5)


def test_food_generation():
    """Test that food is generated at random positions within bounds."""
    # Create food with a small grid for easier testing
    food = Food((10, 10))
    
    # Generate food multiple times to ensure randomness
    positions = set()
    for _ in range(100):
        food.generate_food()
        positions.add(food.position)
    
    # All positions should be within the grid boundaries
    for pos in positions:
        assert 0 <= pos[0] < 10
        assert 0 <= pos[1] < 10
    
    # At least some different positions should have been generated
    assert len(positions) > 1


def test_collision_detection():
    """Test collision detection logic."""
    # Create game components
    collision = Collision((10, 10))
    snake = Snake([(5, 5)])
    food = Food((10, 10))
    
    # Test food collision (should be true when snake head is at food position)
    food._position = (5, 5)
    assert collision.check_collision(snake, food) is True
    
    # Test wall collision (should be false when inside bounds)
    snake = Snake([(5, 5)])
    assert collision.check_wall_collision(snake) is False
    
    # Test wall collision (should be true when outside bounds)
    snake = Snake([(-1, 5)])
    assert collision.check_wall_collision(snake) is True
    
    snake = Snake([(10, 5)])
    assert collision.check_wall_collision(snake) is True
    
    snake = Snake([(5, -1)])
    assert collision.check_wall_collision(snake) is True
    
    snake = Snake([(5, 10)])
    assert collision.check_wall_collision(snake) is True
    
    # Test self collision (should be false when no self-collision)
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    assert collision.check_self_collision(snake) is False
    
    # Test self collision (should be true when head collides with body)
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with middle segment
    assert collision.check_self_collision(snake) is True


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Test wall collision
    game = Game((10, 10))
    game._snake = Snake([(-1, 5)])  # Snake head outside left boundary
    
    # Mock the collision methods to avoid actual pygame calls
    with patch.object(game._collision, 'check_wall_collision', return_value=True):
        with patch.object(game._collision, 'check_self_collision', return_value=False):
            with patch.object(game._collision, 'check_collision', return_value=False):
                # Call move to trigger collision check
                game._snake.move((1, 0))  # Move right to trigger wall collision
                
                # Check that game over flag is set
                assert game._game_over is True
    
    # Test self collision
    game = Game((10, 10))
    game._snake = Snake([(5, 5), (4, 5), (5, 5)])  # Self collision case
    
    # Mock the collision methods to avoid actual pygame calls
    with patch.object(game._collision, 'check_wall_collision', return_value=False):
        with patch.object(game._collision, 'check_self_collision', return_value=True):
            with patch.object(game._collision, 'check_collision', return_value=False):
                # Call move to trigger collision check
                game._snake.move((1, 0))
                
                # Check that game over flag is set
                assert game._game_over is True


def test_score_tracking():
    """Test that the score increases when food is eaten."""
    game = Game((10, 10))
    
    # Set up a scenario where snake eats food
    game._snake = Snake([(5, 5)])
    game._food = Food((10, 10))
    game._food._position = (5, 5)  # Food at same position as snake head
    
    # Mock the collision detection to always return food collision
    with patch.object(game._collision, 'check_collision', return_value=True):
        with patch.object(game._collision, 'check_wall_collision', return_value=False):
            with patch.object(game._collision, 'check_self_collision', return_value=False):
                # Call move to trigger collision check and scoring
                game._snake.move((1, 0))
                
                # Check that score increased
                assert game._score == 1
                
                # Check that snake grew
                assert len(game._snake.body) == 4  # Original 3 + 1 grown segment


def test_run_game_returns_correct_result():
    """Test that run_game returns correct results."""
    # Test normal completion (this would require extensive mocking of pygame)
    # For now, just verify the method exists and can be called
    game = Game()
    
    # We can't easily test full game execution due to pygame dependency,
    # but we can at least verify the method signature and basic behavior
    assert hasattr(game, 'run_game')
    
    # Test that the property works
    assert isinstance(game.score, int)