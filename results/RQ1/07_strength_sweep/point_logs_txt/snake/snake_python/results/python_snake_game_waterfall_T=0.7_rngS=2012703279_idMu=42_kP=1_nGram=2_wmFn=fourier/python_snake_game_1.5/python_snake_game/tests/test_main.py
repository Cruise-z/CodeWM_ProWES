"""
Automated test suite for the Python Snake Game.

This module contains tests for the core game functionality,
focusing on runtime wiring and basic game rules.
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
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.fps == 10
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Test initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move snake
    snake.move()
    assert snake.get_head_position() == (120, 100)  # Move right by segment_size
    
    # Move again
    snake.move()
    assert snake.get_head_position() == (140, 100)  # Move right again


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Initial state
    assert len(snake.get_all_segments()) == 1
    
    # Grow snake
    snake.grow()
    assert len(snake.get_all_segments()) == 2
    
    # Move and verify growth is maintained
    snake.move()
    assert len(snake.get_all_segments()) == 2
    assert snake.get_head_position() == (120, 100)


def test_food_generation():
    """Test food generation logic."""
    food = Food(segment_size=20)
    
    # Test that food is initially not eaten
    assert food.is_eaten is False
    
    # Mock a simple game scenario
    snake_segments = [(0, 0), (20, 0), (40, 0)]
    
    # Generate food
    with patch('random.randint') as mock_randint:
        mock_randint.side_effect = [0, 0, 2, 0]  # First call returns 0,0, second call returns 2,0
        food.generate_food(800, 600, snake_segments)
    
    # Verify food position
    assert food.get_position() == (40, 0)  # Should be at 2*20, 0*20
    assert food.is_eaten is False


def test_food_eaten_marking():
    """Test marking food as eaten."""
    food = Food()
    
    # Initially not eaten
    assert food.is_eaten is False
    
    # Mark as eaten
    food.mark_eaten()
    assert food.is_eaten is True


def test_collision_detection():
    """Test collision detection logic."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    food = Food(segment_size=20)
    
    # Set food at same position as snake head
    food.position = (100, 100)
    
    # Test food collision
    assert Collision.check_food_collision(snake, food) is True
    
    # Test food collision with different positions
    food.position = (200, 200)
    assert Collision.check_food_collision(snake, food) is False


def test_wall_collision():
    """Test wall collision detection."""
    snake = Snake(initial_position=(0, 100), initial_direction=(-1, 0))
    
    # Check collision with left wall
    assert snake.check_collision_with_walls(800, 600) is True
    
    # Move snake away from wall
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    assert snake.check_collision_with_walls(800, 600) is False


def test_self_collision():
    """Test self collision detection."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    snake.grow()  # Make snake longer
    
    # Move snake so head hits body
    snake.move()
    snake.move()
    
    # Check if collision detected
    assert snake.check_collision_with_self() is True


def test_direction_change():
    """Test snake direction changing logic."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain unchanged
    
    # Change to down (valid change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, 1)


def test_runtime_wiring():
    """Test that all components can be imported and instantiated properly."""
    # Test imports work
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test instantiation
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they are correct types
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)