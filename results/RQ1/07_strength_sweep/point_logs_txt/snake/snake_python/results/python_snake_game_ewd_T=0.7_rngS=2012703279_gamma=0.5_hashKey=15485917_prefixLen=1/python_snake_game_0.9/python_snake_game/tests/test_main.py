"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It focuses on testing the integration between the core domain entities and rules
without relying on the UI components.
"""

import pytest
from unittest.mock import Mock, patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(window_width=800, window_height=600, segment_size=20)
    
    assert game is not None
    assert game._window_width == 800
    assert game._window_height == 600
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over == False
    assert game._score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Test initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Should have moved one segment size to the right
    assert snake.head == (120, 100)
    assert len(snake.segments) == 1
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Should have moved one segment size down
    assert snake.head == (120, 120)
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test snake growth when eating food."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Should now have two segments
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test food generation at valid positions."""
    food = Food(segment_size=20)
    
    # Test with empty snake segments
    food.generate_food((800, 600), [])
    
    assert food.generated == True
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Position should be within bounds and aligned to segment size
    x, y = food.position
    assert x % 20 == 0
    assert y % 20 == 0
    assert 0 <= x < 800
    assert 0 <= y < 600


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision()
    
    # Test wall collision - snake at boundary
    snake = Snake(initial_position=(0, 100), segment_size=20)
    bounds = (800, 600)
    
    result = collision.check_wall_collision(snake, bounds)
    assert result == True
    
    # Test self collision - snake at its own head position (this would require more complex setup)
    # But we'll test the food collision instead
    
    # Test food collision - snake head at food position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    food._position = (100, 100)
    food._generated = True
    
    result = collision.check_food_collision(snake, food)
    assert result == True
    
    # Test food collision - snake head not at food position
    food._position = (120, 100)
    result = collision.check_food_collision(snake, food)
    assert result == False


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    game = Game(window_width=800, window_height=600, segment_size=20)
    
    # Test wall collision
    game._snake = Snake(initial_position=(-20, 100), segment_size=20)  # Head out of bounds
    
    # Mock the render and handle_input methods to avoid pygame dependency
    with patch.object(game, '_handle_input'), \
         patch.object(game, '_render'):
        
        # This should trigger game over due to wall collision
        game._update_game_state()
        
        assert game._game_over == True


def test_score_tracking():
    """Test that score increases when snake eats food."""
    game = Game(window_width=800, window_height=600, segment_size=20)
    
    # Mock food to be immediately collidable
    game._food._position = game._snake.head
    game._food._generated = True
    
    # Mock the render method to avoid pygame dependency
    with patch.object(game, '_render'):
        # This should trigger food collision and score increase
        game._update_game_state()
        
        assert game._score == 1
        assert len(game._snake.segments) == 2  # Snake should have grown


def test_direction_change_prevention():
    """Test that snake cannot reverse into itself."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Start moving right
    snake.change_direction((1, 0))
    
    # Try to reverse left (should be ignored)
    snake.change_direction((-1, 0))
    
    # Direction should still be right
    assert snake._direction == (1, 0)
    
    # Try to move up (should be accepted)
    snake.change_direction((0, -1))
    
    # Direction should now be up
    assert snake._direction == (0, -1)