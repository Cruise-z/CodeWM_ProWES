"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on testing the integration between the main components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert isinstance(game, Game)
    assert game.score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_game_method_exists():
    """Test that run_game method exists and can be called."""
    game = Game()
    
    # We can't fully test the pygame-dependent run_game method
    # but we can ensure it exists and doesn't crash on basic setup
    assert hasattr(game, 'run_game')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert snake.head == (5, 5)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (6, 5)
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    assert snake.head == (6, 6)


def test_food_generation():
    """Test food position generation."""
    food = Food(10, 10)
    
    # Check that food has a valid initial position
    pos = food.position
    assert isinstance(pos, tuple)
    assert len(pos) == 2
    assert 0 <= pos[0] < 10
    assert 0 <= pos[1] < 10


def test_collision_detection():
    """Test basic collision detection logic."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Test boundary collision (snake at edge)
    snake_at_edge = Snake((0, 5))  # Head at left boundary
    assert collision.check_boundary_collision(snake_at_edge) == True
    
    # Test no boundary collision (snake inside grid)
    assert collision.check_boundary_collision(snake) == False
    
    # Test self collision (snake collides with itself)
    snake_self_collision = Snake((5, 5))
    snake_self_collision.grow()  # Add a segment
    snake_self_collision.move()  # Move to create self-collision
    # Manually set segments to create a self collision scenario
    snake_self_collision._segments = [(5, 5), (6, 5), (5, 5)]  # Head collides with body
    assert collision.check_self_collision(snake_self_collision) == True
    
    # Test no self collision
    assert collision.check_self_collision(snake) == False
    
    # Test food collision
    food.position = (5, 5)  # Place food at snake head
    assert collision.check_food_collision(snake, food) == True
    
    # Test no food collision
    food.position = (100, 100)  # Place food far away
    assert collision.check_food_collision(snake, food) == False


def test_game_score_updates():
    """Test that game score updates when food is eaten."""
    game = Game()
    
    # Initially score should be 0
    assert game.score == 0
    
    # Mock the collision detection to simulate food collision
    with patch.object(game._collision, 'check_food_collision', return_value=True):
        with patch.object(game._collision, 'check_boundary_collision', return_value=False):
            with patch.object(game._collision, 'check_self_collision', return_value=False):
                
                # Mock the food regeneration to avoid complex mocking
                with patch.object(game._food, 'regenerate_food'):
                    # Call update game state directly to trigger scoring
                    game._update_game_state()
                    
                    # Score should increase by 10
                    assert game.score == 10


def test_game_reset():
    """Test that game can be reset to initial state."""
    game = Game()
    
    # Modify game state
    game._score = 50
    game._snake.change_direction((1, 0))
    game._snake.move()
    
    # Reset game
    game.reset_game()
    
    # Check that game state is reset
    assert game.score == 0
    assert game._snake.head == (10, 10)  # Default initial position
    assert game._snake._direction == (1, 0)  # Default direction


def test_snake_growth():
    """Test that snake grows when eating food."""
    snake = Snake((5, 5))
    
    # Record initial segments
    initial_segments = snake.segments.copy()
    
    # Grow snake
    snake.grow()
    
    # Check that snake has grown
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Last segment should be duplicated


def test_snake_direction_change():
    """Test that snake changes direction properly."""
    snake = Snake((5, 5))
    
    # Check initial direction
    assert snake._direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Trying to go down (reverse of up)
    assert snake._direction == (0, -1)  # Should remain unchanged
    
    # Change to left
    snake.change_direction((-1, 0))
    assert snake._direction == (-1, 0)