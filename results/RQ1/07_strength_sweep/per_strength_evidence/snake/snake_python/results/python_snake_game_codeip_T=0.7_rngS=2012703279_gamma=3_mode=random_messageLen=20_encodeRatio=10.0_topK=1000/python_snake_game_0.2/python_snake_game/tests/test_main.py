"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and instantiated correctly, and that basic game logic works.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all required modules can be imported successfully."""
    # This test ensures the imports work as expected
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    # Check that all attributes are properly set
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.initial_speed == 10
    
    # Check that game objects are properly created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Check initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Check initial properties
    assert snake.segment_size == 20
    assert snake.head == initial_pos
    assert len(snake.segments) == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Check initial properties
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create test snake and food
    snake = Snake((100, 100), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Test snake-food collision when they're at the same position
    food.position = (100, 100)
    assert Collision.check_snake_food_collision(snake, food) is True
    
    # Test snake-food collision when they're at different positions
    food.position = (120, 120)
    assert Collision.check_snake_food_collision(snake, food) is False


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake((100, 100), segment_size=20)
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that head moved correctly
    expected_new_head = (120, 100)  # Moving right by 20 pixels
    assert snake.head == expected_new_head
    
    # Check that the body follows (should have one segment now)
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake((100, 100), segment_size=20)
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that length increased
    assert len(snake.segments) == initial_length + 1
    
    # Check that new segment is at the tail position
    tail = snake.segments[-1]
    assert tail == (100, 100)


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    snake = Snake((100, 100), segment_size=20)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)
    
    # Change to left direction
    snake.change_direction((-1, 0))
    assert snake.direction == (-1, 0)


def test_boundary_collision():
    """Test boundary collision detection."""
    # Create a snake near the boundary
    snake = Snake((0, 100), segment_size=20)
    game = Game()
    
    # Test collision when snake hits left boundary
    result = Collision.check_snake_boundary_collision(
        snake, game.grid_width, game.grid_height, game.segment_size
    )
    assert result is True
    
    # Move snake inside boundary
    snake = Snake((100, 100), segment_size=20)
    result = Collision.check_snake_boundary_collision(
        snake, game.grid_width, game.grid_height, game.segment_size
    )
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    # Create a snake that will collide with itself
    snake = Snake((100, 100), segment_size=20)
    snake.grow()  # Add a segment
    snake.move()  # Move to create self-collision scenario
    
    # Manually create a self-collision situation
    snake._segments = [(100, 100), (120, 100), (100, 100)]  # Head collides with body
    
    result = Collision.check_snake_self_collision(snake)
    assert result is True


def test_game_restart():
    """Test that game restart functionality works."""
    game = Game()
    
    # Modify game state
    game.score = 50
    game.game_over = True
    game.paused = True
    
    # Restart game
    game.restart_game()
    
    # Check that game state is reset
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)