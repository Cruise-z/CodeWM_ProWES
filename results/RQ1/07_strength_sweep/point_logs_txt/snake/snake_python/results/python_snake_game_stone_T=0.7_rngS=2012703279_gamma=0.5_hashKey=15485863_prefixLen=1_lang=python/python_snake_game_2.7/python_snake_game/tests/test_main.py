"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game initializes correctly with default values."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_game_method_exists():
    """Test that Game has the run_game method."""
    game = Game()
    
    # Should have the run_game method
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))


def test_snake_movement_and_growth():
    """Test basic snake movement and growth functionality."""
    # Create a simple snake at position (20, 20)
    snake = Snake((20, 20), 20)
    
    # Test initial state
    assert snake.head == (20, 20)
    assert len(snake.body) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Should have moved right by 20 pixels
    assert snake.head == (40, 20)
    
    # Grow snake
    snake.grow()
    
    # Should now have 2 segments
    assert len(snake.body) == 2
    assert snake.body[1] == (20, 20)  # Tail should be at original head position


def test_food_generation():
    """Test food generation works correctly."""
    food = Food(20)
    
    # Initially marked as eaten
    assert food.is_eaten() is True
    
    # Generate food
    food.generate_food(800, 600)
    
    # Should no longer be eaten
    assert food.is_eaten() is False
    
    # Position should be within bounds
    pos = food.position
    assert 0 <= pos[0] <= 780  # 800 - 20
    assert 0 <= pos[1] <= 580  # 600 - 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake and food
    snake = Snake((20, 20), 20)
    food = Food(20)
    food._position = (20, 20)  # Place food at snake head
    
    # Test food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Test boundary collision (snake at edge)
    snake_edge = Snake((0, 0), 20)
    boundaries = (800, 600)
    assert Collision.check_boundary_collision(snake_edge, boundaries) is False  # Not at boundary
    
    # Test self collision (create a snake with body segments)
    snake_self = Snake((20, 20), 20)
    snake_self.grow()  # Make it longer
    snake_self.move()  # Move to create potential self collision
    
    # Should not collide with itself in this simple case
    assert Collision.check_self_collision(snake_self) is False


def test_game_over_conditions():
    """Test that game over conditions are properly handled."""
    game = Game(800, 600, (20, 20), 20)
    
    # Test boundary collision
    # Move snake to boundary
    game._snake.change_direction((0, 1))  # Move down
    game._snake.move()
    game._snake.move()
    
    # Simulate collision check
    collision_result = game._collision.check_collision(
        game._snake, 
        game._food, 
        (800, 600)
    )
    
    # Should not immediately end game since we haven't actually hit boundary
    assert game.game_over is False
    assert collision_result != "boundary"


def test_score_tracking():
    """Test that score is properly tracked during gameplay."""
    game = Game()
    
    # Initial score should be 0
    assert game.score == 0
    
    # Grow snake (simulate eating food)
    game._snake.grow()
    game._score += 1
    
    # Score should be 1
    assert game.score == 1
    
    # Grow again
    game._snake.grow()
    game._score += 1
    
    # Score should be 2
    assert game.score == 2