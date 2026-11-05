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
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_running')
    assert hasattr(game, '_score')


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((5, 5))
    
    # Initial position should be (5, 5)
    assert snake.get_position() == (5, 5)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # After moving right, position should be (6, 5)
    assert snake.get_position() == (6, 5)


def test_snake_growth():
    """Test that the snake grows when eating food."""
    snake = Snake((5, 5))
    
    # Initial segments count
    initial_segments = len(snake.get_segments())
    assert initial_segments == 1
    
    # Grow snake
    snake.grow()
    
    # Segments count should increase by 1
    assert len(snake.get_segments()) == initial_segments + 1


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(10, 10)
    
    position = food.get_position()
    
    # Position should be within grid bounds
    assert 0 <= position[0] < 10
    assert 0 <= position[1] < 10


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Set food position to match snake head
    food._position = (5, 5)
    
    collision = Collision(10, 10)
    
    # Should detect collision
    assert collision.check_collision(snake, food) is True


def test_wall_collision():
    """Test collision detection with game boundaries."""
    snake = Snake((0, 5))  # At left edge
    
    collision = Collision(10, 10)
    
    # Should detect collision with left wall
    assert collision.check_wall_collision(snake) is True
    
    # Move snake to center
    snake = Snake((5, 5))
    assert collision.check_wall_collision(snake) is False


def test_self_collision():
    """Test collision detection with snake's own body."""
    snake = Snake((5, 5))
    snake.grow()  # Add a segment
    snake.move()  # Move to create potential self-collision
    
    # Manually set a position that would cause self-collision
    snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head collides with segment
    
    collision = Collision(10, 10)
    
    # Should detect self-collision
    assert collision.check_self_collision(snake) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Test wall collision
    snake = Snake((0, 5))  # At left edge
    collision = Collision(10, 10)
    
    assert collision.check_game_over(snake) is True
    
    # Test self collision
    snake = Snake((5, 5))
    snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head collides with segment
    assert collision.check_game_over(snake) is True
    
    # Test no collision
    snake = Snake((5, 5))
    assert collision.check_game_over(snake) is False


def test_game_score_increment():
    """Test that score increments when food is eaten."""
    game = Game()
    
    # Mock the food position to match snake head
    game._food._position = game._snake.get_position()
    
    # Store initial score
    initial_score = game._score
    
    # Simulate eating food
    game._update()
    
    # Score should have increased
    assert game._score == initial_score + 10


def test_snake_direction_change():
    """Test that snake direction changes correctly."""
    snake = Snake((5, 5))
    
    # Initial direction should be right (1, 0)
    initial_direction = snake._direction
    assert initial_direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))
    assert snake._direction == (0, -1)


def test_food_regeneration():
    """Test that food is regenerated at valid positions."""
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Regenerate food avoiding snake segments
    food.regenerate_food(snake.get_segments())
    
    # Food position should not be at snake head
    assert food.get_position() != snake.get_position()


def test_headless_game_functionality():
    """Test core game logic without UI dependencies."""
    game = Game()
    
    # Verify game components exist
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial state
    assert game._running is False
    assert game._score == 0
    
    # Verify snake starts at correct position
    assert game._snake.get_position() == (10, 10)
    
    # Verify food is placed somewhere
    food_pos = game._food.get_position()
    assert 0 <= food_pos[0] < game._grid_width
    assert 0 <= food_pos[1] < game._grid_height


def test_runtime_wiring():
    """Test that all components work together properly."""
    # Create all components individually
    snake = Snake()
    food = Food(20, 15)
    collision = Collision(20, 15)
    
    # Verify they can be instantiated without errors
    assert snake is not None
    assert food is not None
    assert collision is not None
    
    # Verify snake properties
    assert len(snake.get_segments()) == 1
    assert snake.get_position() == (10, 10)
    
    # Verify food properties
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Verify collision properties
    assert collision._grid_width == 20
    assert collision._grid_height == 15
    
    # Verify that all components can work together
    # This simulates a small portion of the game logic
    initial_head = snake.get_position()
    
    # Move snake
    snake.move()
    
    # Verify head moved
    new_head = snake.get_position()
    assert new_head != initial_head
    assert new_head == (11, 10)  # Moving right from (10, 10)
    
    # Verify collision works with different positions
    test_snake = Snake((5, 5))
    test_food = Food(10, 10)
    test_food._position = (5, 5)  # Same position
    
    assert collision.check_collision(test_snake, test_food) is True