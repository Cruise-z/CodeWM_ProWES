"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the core modules can
be imported and used correctly without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all core game modules can be imported successfully."""
    # This test ensures that the imports work correctly
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with valid parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    assert snake.head == initial_pos
    assert len(snake.body) == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_snake_movement():
    """Test that Snake moves correctly in the default direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved right by segment size
    expected_head = (original_head[0] + 20, original_head[1])
    assert snake.head == expected_head


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, segment_size=20)
    
    # Store original body length
    original_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Body should have grown by one segment
    assert len(snake.body) == original_length + 1


def test_food_generation():
    """Test that Food can be initialized and generates positions."""
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Position should be set initially
    assert food.position is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_food_generation_no_overlap():
    """Test that Food generates positions that don't overlap with snake."""
    # Create a snake at position (20, 20)
    snake = Snake((20, 20), segment_size=20)
    
    # Create food
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Generate new food that avoids snake
    food.generate_food(snake.body)
    
    # Food position should not overlap with snake
    assert food.position not in snake.body


def test_collision_detection():
    """Test that Collision can detect food collision."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test collision when snake head is at same position as food
    snake_head = (40, 40)
    food_position = (40, 40)
    
    assert collision.check_food_collision(snake_head, food_position) is True
    
    # Test no collision when positions differ
    snake_head = (40, 40)
    food_position = (60, 60)
    
    assert collision.check_food_collision(snake_head, food_position) is False


def test_wall_collision():
    """Test that Collision detects wall collisions."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Test collision with left wall
    snake_head = (-20, 100)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test collision with top wall
    snake_head = (100, -20)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test collision with right wall
    snake_head = (800, 100)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test collision with bottom wall
    snake_head = (100, 600)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test no collision within bounds
    snake_head = (100, 100)
    assert collision.check_wall_collision(snake_head) is False


def test_self_collision():
    """Test that Collision detects self-collisions."""
    collision = Collision(grid_width=40, grid_height=30, segment_size=20)
    
    # Create a snake with a self-intersection
    snake_body = [(100, 100), (120, 100), (140, 100), (140, 120), (120, 120), (100, 120), (100, 100)]
    
    # Test collision at head position (should be True since head overlaps with tail)
    snake_head = (100, 100)
    assert collision.check_self_collision(snake_head, snake_body) is True
    
    # Test no collision at different position
    snake_head = (200, 200)
    assert collision.check_self_collision(snake_head, snake_body) is False


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game is not None
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_collision')
    assert hasattr(game, '_game_over')
    assert hasattr(game, '_score')


def test_game_state_reset():
    """Test that Game properly resets state when restarted."""
    game = Game()
    
    # Simulate some game actions
    game._score = 50
    game._game_over = True
    
    # Mock the restart method to avoid actual pygame operations
    with patch.object(game, '_restart_game') as mock_restart:
        game._restart_game()
        mock_restart.assert_called_once()
    
    # After restart, game should be reset
    assert game._score == 0
    assert game._game_over is False