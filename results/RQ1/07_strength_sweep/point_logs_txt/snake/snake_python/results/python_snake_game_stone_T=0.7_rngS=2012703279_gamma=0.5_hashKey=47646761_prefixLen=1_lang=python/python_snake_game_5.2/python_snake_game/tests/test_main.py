"""
Automated test suite for the snake game protocol.

This module contains tests for the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized with default parameters."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    assert snake is not None
    assert snake.head == (10, 10)
    assert snake.segments == initial_position


def test_food_initialization():
    """Test that the Food class can be initialized with default parameters."""
    grid_size = (20, 20)
    food = Food(grid_size)
    
    assert food is not None
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized with default parameters."""
    grid_size = (20, 20)
    collision = Collision(grid_size)
    
    assert collision is not None
    assert hasattr(collision, '_grid_width')
    assert hasattr(collision, '_grid_height')


def test_snake_movement():
    """Test that the snake can move correctly."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one step to the right (default direction)
    expected_new_head = (original_head[0] + 1, original_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    
    # Store original segments count
    original_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Length should have increased by one
    assert len(snake.segments) == original_length + 1
    # Tail should be duplicated
    assert snake.segments[-1] == snake.segments[-2]


def test_food_generation_not_on_snake():
    """Test that generated food does not appear on top of the snake."""
    grid_size = (20, 20)
    initial_position = [(10, 10), (9, 10), (8, 10)]
    snake = Snake(initial_position)
    food = Food(grid_size, (15, 15))  # Place food at a known position
    
    # Generate new food position
    food.generate_food(snake.segments)
    
    # Verify that the new food position is not on the snake
    assert food.position not in snake.segments


def test_boundary_collision_detection():
    """Test that boundary collisions are detected correctly."""
    grid_size = (20, 20)
    collision = Collision(grid_size)
    
    # Create a snake positioned at the boundary
    snake = Snake([(0, 10)])  # Head at boundary
    food = Food(grid_size)
    
    # Check for boundary collision
    result = collision.check_collision(snake, food)
    
    assert result == "boundary"


def test_self_collision_detection():
    """Test that self-collisions are detected correctly."""
    grid_size = (20, 20)
    collision = Collision(grid_size)
    
    # Create a snake with head overlapping its body
    snake = Snake([(10, 10), (11, 10), (10, 10)])  # Head overlaps body
    food = Food(grid_size)
    
    # Check for self collision
    result = collision.check_collision(snake, food)
    
    assert result == "self"


def test_food_collision_detection():
    """Test that food collisions are detected correctly."""
    grid_size = (20, 20)
    collision = Collision(grid_size)
    
    # Create a snake with head at the same position as food
    snake = Snake([(10, 10)])
    food = Food(grid_size, (10, 10))  # Food at same position as snake head
    
    # Check for food collision
    result = collision.check_collision(snake, food)
    
    assert result == "food"