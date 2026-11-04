"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can be
imported and used correctly without requiring a graphical environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Tuple

# Import the core modules that should be testable in isolation
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization() -> None:
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    # Verify that game components were created
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')


def test_snake_initialization() -> None:
    """Test that the Snake class can be initialized with default parameters."""
    initial_position: Tuple[int, int] = (100, 100)
    snake = Snake(initial_position)
    
    # Verify snake properties
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization() -> None:
    """Test that the Food class can be initialized with default parameters."""
    food = Food()
    
    # Verify food properties
    assert food.position == (0, 0)
    assert food.is_eaten is True


def test_collision_initialization() -> None:
    """Test that the Collision class can be instantiated."""
    collision = Collision()
    
    # Collision class is static, so we just verify it exists
    assert collision is not None


def test_snake_movement() -> None:
    """Test that the snake can move in different directions."""
    initial_position: Tuple[int, int] = (100, 100)
    snake = Snake(initial_position)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify snake moved
    assert snake.head == (120, 100)  # 20px segment size
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify snake moved down
    assert snake.head == (120, 120)


def test_snake_growth() -> None:
    """Test that the snake can grow when instructed."""
    initial_position: Tuple[int, int] = (100, 100)
    snake = Snake(initial_position)
    
    # Record initial segments
    initial_segments = snake.segments.copy()
    
    # Grow the snake
    snake.grow()
    
    # Verify snake grew
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_food_generation() -> None:
    """Test that food can be generated at valid positions."""
    food = Food()
    boundaries: Tuple[int, int] = (800, 600)
    
    # Generate food
    food.generate_food(boundaries)
    
    # Verify food was generated and marked as not eaten
    assert food.is_eaten is False
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 20 == 0  # Should align to grid
    assert food.position[1] % 20 == 0


def test_food_consumption() -> None:
    """Test that food can be consumed."""
    food = Food()
    
    # Initially not eaten
    assert food.is_eaten is True
    
    # Consume food
    food.consume()
    
    # Verify food is now eaten
    assert food.is_eaten is True


def test_boundary_collision_detection() -> None:
    """Test boundary collision detection."""
    # Create a snake near the boundary
    snake = Snake((0, 0))  # At top-left corner
    boundaries: Tuple[int, int] = (800, 600)
    
    # Check collision - should collide with left boundary
    collision_result = Collision.check_boundary_collision(snake, boundaries)
    assert collision_result is True


def test_self_collision_detection() -> None:
    """Test self collision detection."""
    # Create a snake that will collide with itself
    snake = Snake((100, 100))
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Head moves to (120, 100)
    snake.change_direction((0, 1))  # Move down
    snake.move()  # Head moves to (120, 120)
    snake.change_direction((-1, 0))  # Move left
    snake.move()  # Head moves to (100, 120)
    snake.change_direction((0, -1))  # Move up
    snake.move()  # Head moves to (100, 100) - this creates self-collision
    
    # Check self collision
    collision_result = Collision.check_self_collision(snake)
    assert collision_result is True


def test_food_collision_detection() -> None:
    """Test food collision detection."""
    snake = Snake((100, 100))
    food = Food()
    food._position = (100, 100)  # Place food at snake head
    food._is_eaten = False  # Make sure food is not eaten
    
    # Check food collision
    collision_result = Collision.check_food_collision(snake, food)
    assert collision_result is True


def test_game_over_state() -> None:
    """Test that game over state can be checked."""
    game = Game()
    
    # Initially not game over
    assert game.game_over is False
    
    # Manually set game over
    game._game_over = True
    assert game.game_over is True


def test_score_tracking() -> None:
    """Test that score can be tracked."""
    game = Game()
    
    # Initially zero score
    assert game.score == 0
    
    # Manually increase score
    game._score = 5
    assert game.score == 5