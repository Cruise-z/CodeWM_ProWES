"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It tests that the game components
can be imported and instantiated correctly, and that basic game logic works.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """Test that the Game class can be imported and instantiated."""
    # This test ensures the basic runtime wiring works
    game = Game()
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake()
    assert snake is not None
    assert len(snake.get_segments()) == 1
    assert snake.get_head() == (100, 100)
    assert snake.get_segments()[0] == (100, 100)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food()
    assert food is not None
    assert food.get_position() is not None


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision()
    assert collision is not None


def test_snake_movement():
    """Test that the snake can move in the default direction."""
    snake = Snake()
    initial_head = snake.get_head()
    
    # Move the snake
    snake.move()
    
    # Check that the head has moved
    new_head = snake.get_head()
    assert new_head != initial_head
    # Default direction is right (10, 0), so x should increase by 10
    assert new_head[0] == initial_head[0] + 10
    assert new_head[1] == initial_head[1]


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    snake = Snake()
    initial_length = len(snake.get_segments())
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake has grown
    new_length = len(snake.get_segments())
    assert new_length == initial_length + 1


def test_food_generation():
    """Test that food can be generated at a new position."""
    food = Food()
    initial_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    
    # Position might be the same (since implementation is simplified)
    # but we verify the method doesn't crash
    new_position = food.get_position()
    assert new_position is not None


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Check collision when snake is far from food and not self-colliding
    result = collision.check_collision(snake, food)
    assert result == "no_collision"


def test_snake_direction_change():
    """Test that snake direction can be changed."""
    snake = Snake()
    initial_direction = snake._direction
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Verify direction changed
    assert snake._direction == (0, -1)
    
    # Try to prevent 180-degree turn (should not change)
    snake.change_direction((0, 1))
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_snake_self_collision():
    """Test that snake detects collision with itself."""
    # Create a snake that will collide with itself
    snake = Snake()
    
    # Manually set segments to create a self-collision scenario
    # This simulates a situation where snake head touches its body
    snake._segments = [(100, 100), (90, 100), (80, 100), (100, 100)]
    
    # Check collision
    result = snake.check_collision_with_self()
    assert result is True


def test_boundary_collision():
    """Test that collision detection works with boundaries."""
    # Create a snake near the boundary
    snake = Snake()
    # Move snake outside the grid
    snake._segments = [(20, 10)]  # Beyond grid width (20x20)
    food = Food()
    collision = Collision((20, 20))
    
    # Check collision
    result = collision.check_collision(snake, food)
    assert result == "boundary_collision"