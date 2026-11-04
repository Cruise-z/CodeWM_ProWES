"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game logic works.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_import_and_instantiation():
    """Test that the Game class can be imported and instantiated."""
    game = Game()
    assert game is not None
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')
    assert hasattr(game, 'game_over')


def test_snake_import_and_instantiation():
    """Test that the Snake class can be imported and instantiated."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, 'segments')
    assert hasattr(snake, 'direction')
    assert hasattr(snake, 'grow_pending')
    assert snake.segments == [(100, 100)]
    assert snake.direction == (1, 0)


def test_food_import_and_instantiation():
    """Test that the Food class can be imported and instantiated."""
    food = Food()
    assert food is not None
    assert hasattr(food, 'grid_width')
    assert hasattr(food, 'grid_height')
    assert hasattr(food, 'segment_size')
    assert hasattr(food, 'position')
    # Food position should be set to some valid coordinate
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_import_and_instantiation():
    """Test that the Collision class can be imported and instantiated."""
    collision = Collision()
    assert collision is not None
    assert hasattr(collision, 'grid_width')
    assert hasattr(collision, 'grid_height')
    assert hasattr(collision, 'segment_size')


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Initial state
    assert snake.get_head_position() == (100, 100)
    assert len(snake.get_all_segments()) == 1
    
    # Move snake
    snake.move()
    assert snake.get_head_position() == (120, 100)  # Moving right by segment size
    
    # Change direction and move
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.get_head_position() == (120, 80)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake(initial_position=(100, 100))
    
    # Initially has one segment
    assert len(snake.get_all_segments()) == 1
    
    # Grow snake
    snake.grow()
    snake.move()  # This should add a segment
    
    # Should now have two segments
    assert len(snake.get_all_segments()) == 2
    assert snake.get_head_position() == (120, 100)


def test_food_generation():
    """Test food generation functionality."""
    food = Food(grid_width=10, grid_height=10, segment_size=20)
    
    # Store initial position
    old_position = food.get_position()
    
    # Generate new food
    food.generate_food()
    new_position = food.get_position()
    
    # Position should have changed
    assert old_position != new_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple scenario where snake and food are at same position
    snake = Snake(initial_position=(0, 0))
    food = Food(segment_size=20)
    # Manually set food to same position as snake head for testing
    food.position = (0, 0)
    
    collision = Collision(segment_size=20)
    
    # Check collision - should be True since both at (0,0)
    result = collision.check_collision(snake, food)
    assert result is True
    
    # Move snake away
    snake.move()
    # Now they should not collide
    result = collision.check_collision(snake, food)
    assert result is False


def test_boundary_collision():
    """Test boundary collision detection."""
    snake = Snake(initial_position=(0, 0))
    # Create a small grid to easily test boundary conditions
    collision = Collision(grid_width=5, grid_height=5, segment_size=20)
    
    # Snake at origin should not collide with boundary (within grid)
    result = collision.check_boundary_collision(snake)
    assert result is False
    
    # Move snake outside grid
    snake.segments = [(100, 100)]  # Outside the 5x5 grid
    result = collision.check_boundary_collision(snake)
    assert result is True


def test_game_over_conditions():
    """Test basic game over conditions."""
    # Test self collision
    snake = Snake(initial_position=(100, 100))
    snake.segments = [(100, 100), (80, 100), (60, 100), (100, 100)]  # Self collision
    assert snake.check_collision_with_self() is True
    
    # Test boundary collision
    snake = Snake(initial_position=(0, 0))
    collision = Collision(grid_width=5, grid_height=5, segment_size=20)
    snake.segments = [(1000, 1000)]  # Far outside grid
    assert collision.check_boundary_collision(snake) is True