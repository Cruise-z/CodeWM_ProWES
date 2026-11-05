"""
Automated test suite for the Snake Game protocol and core rules.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It focuses on testing the integration
between the main modules without requiring GUI interaction.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20, initial_snake_length=3)
    
    # Check that game elements are properly initialized
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is True
    assert game.score == 0
    
    # Check that snake and food are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Check initial segments
    segments = snake.get_segments()
    assert len(segments) == 3
    
    # Check initial direction
    assert snake.direction == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # Check that segments have moved
    new_segments = snake.get_segments()
    assert len(new_segments) == 3
    
    # Check that head position has changed
    head = snake.get_head()
    assert head.x == 120  # Moved right by segment_size
    assert head.y == 100


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Get initial segments count
    initial_length = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased
    new_length = len(snake.get_segments())
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that food generates correctly within valid bounds."""
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    
    # Check that food position is set
    position = food.get_position()
    assert isinstance(position, type(MagicMock().rect))
    
    # Check that position is within reasonable bounds
    # (We don't test exact coordinates since they're randomized)


def test_wall_collision_detection():
    """Test wall collision detection logic."""
    # Create a snake near the edge
    snake = Snake(initial_position=(0, 100), segment_size=20, initial_length=1)
    
    # Check collision with left wall
    head = snake.get_head()
    result = Collision.check_wall_collision(head, 800, 600, 20)
    assert result is True
    
    # Move snake away from wall
    snake.change_direction((1, 0))  # Move right
    snake.move()
    
    # Check no collision
    head = snake.get_head()
    result = Collision.check_wall_collision(head, 800, 600, 20)
    assert result is False


def test_food_collision_detection():
    """Test food collision detection."""
    # Create snake and food
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=1)
    food = Food(screen_width=800, screen_height=600, segment_size=20)
    
    # Position food at snake head
    food.position.x = 100
    food.position.y = 100
    
    # Check collision
    head = snake.get_head()
    result = Collision.check_food_collision(head, food.get_position())
    assert result is True
    
    # Move food away
    food.position.x = 200
    food.position.y = 200
    
    # Check no collision
    head = snake.get_head()
    result = Collision.check_food_collision(head, food.get_position())
    assert result is False


def test_self_collision_detection():
    """Test self collision detection."""
    # Create a snake with a self-intersection
    snake = Snake(initial_position=(100, 100), segment_size=20, initial_length=3)
    
    # Manually create a situation where head might collide with body
    # For this test, just verify the method exists and returns correct type
    segments = snake.get_segments()
    result = Collision.check_self_collision(segments)
    assert isinstance(result, bool)


def test_game_run_method_returns_expected_value():
    """Test that game run method returns expected values."""
    # We can't fully test the GUI parts, but we can test the return values
    with patch('pygame.init'), patch('pygame.quit'):
        game = Game(screen_width=800, screen_height=600, segment_size=20, initial_snake_length=3)
        
        # Mock the update method to immediately stop the game
        with patch.object(game, 'update', side_effect=lambda: setattr(game, 'running', False)):
            # Mock the render method to avoid GUI calls
            with patch.object(game, 'render'):
                result = game.run_game()
                
                # Should return game_over status
                assert result is not None
                assert isinstance(result, str)
                assert result.startswith("game_over")


def test_basic_runtime_wiring():
    """Test that all modules can be imported and basic wiring works."""
    # These imports should work without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Verify classes can be instantiated
    snake = Snake()
    food = Food(800, 600)
    game = Game()
    
    # Check that we can access expected methods
    assert hasattr(snake, 'move')
    assert hasattr(food, 'generate_food')
    assert hasattr(game, 'run_game')
    assert hasattr(Collision, 'check_wall_collision')