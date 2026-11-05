"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and initialized correctly, and that fundamental game
logic works as expected.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Tuple

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized with default parameters."""
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.snake.segment_size == 20
    assert game.food.segment_size == 20


def test_snake_initialization():
    """Test that the Snake class can be initialized with given parameters."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Verify snake attributes
    assert snake.segment_size == 20
    assert snake.segments == [initial_pos]
    assert snake.direction == (1, 0)  # Default direction is right


def test_snake_movement():
    """Test that the snake moves correctly in its current direction."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Store original position
    original_head = snake.get_head_position()
    
    # Move the snake
    snake.move()
    
    # Verify head moved correctly
    new_head = snake.get_head_position()
    expected_head = (original_head[0] + 20, original_head[1])  # Moving right
    assert new_head == expected_head
    
    # Verify segments list was updated
    assert len(snake.get_all_segments()) == 1


def test_snake_growth():
    """Test that the snake grows when the grow method is called."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Store original length
    original_length = len(snake.get_all_segments())
    
    # Grow the snake
    snake.grow()
    
    # Verify snake grew
    new_length = len(snake.get_all_segments())
    assert new_length == original_length + 1
    
    # Verify new segment is at the tail position
    tail_pos = snake.get_all_segments()[-1]
    assert tail_pos == initial_pos


def test_food_initialization():
    """Test that the Food class can be initialized with given parameters."""
    food = Food(40, 30, 20)  # 40x30 grid with 20px segments
    
    # Verify food attributes
    assert food.grid_width == 40
    assert food.grid_height == 30
    assert food.segment_size == 20
    assert isinstance(food.position, tuple)


def test_food_generation():
    """Test that food generates a valid position within the grid."""
    food = Food(40, 30, 20)
    
    # Generate new food position
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Position should have changed
    assert old_position != new_position
    
    # Position should be within valid pixel range
    x, y = new_position
    assert 0 <= x < 800  # 40 * 20
    assert 0 <= y < 600  # 30 * 20


def test_wall_collision_detection():
    """Test wall collision detection logic."""
    # Test collision with left boundary
    head_pos = (-1, 100)
    result = Collision.check_wall_collision(head_pos, 800, 600, 20)
    assert result is True
    
    # Test collision with top boundary
    head_pos = (100, -1)
    result = Collision.check_wall_collision(head_pos, 800, 600, 20)
    assert result is True
    
    # Test collision with right boundary
    head_pos = (800, 100)
    result = Collision.check_wall_collision(head_pos, 800, 600, 20)
    assert result is True
    
    # Test collision with bottom boundary
    head_pos = (100, 600)
    result = Collision.check_wall_collision(head_pos, 800, 600, 20)
    assert result is True
    
    # Test no collision
    head_pos = (100, 100)
    result = Collision.check_wall_collision(head_pos, 800, 600, 20)
    assert result is False


def test_food_collision_detection():
    """Test food collision detection logic."""
    # Test collision when snake head is at food position
    head_pos = (100, 100)
    food_pos = (100, 100)
    result = Collision.check_food_collision(head_pos, food_pos, 20)
    assert result is True
    
    # Test no collision when positions differ
    head_pos = (100, 100)
    food_pos = (120, 100)
    result = Collision.check_food_collision(head_pos, food_pos, 20)
    assert result is False


def test_self_collision_detection():
    """Test self collision detection logic."""
    # Test no collision with empty segments list
    segments = []
    result = Collision.check_self_collision(segments)
    assert result is False
    
    # Test no collision with single segment
    segments = [(100, 100)]
    result = Collision.check_self_collision(segments)
    assert result is False
    
    # Test no collision with two different segments
    segments = [(100, 100), (120, 100)]
    result = Collision.check_self_collision(segments)
    assert result is False
    
    # Test collision with head matching another segment
    segments = [(100, 100), (120, 100), (100, 100)]
    result = Collision.check_self_collision(segments)
    assert result is True


def test_game_over_state():
    """Test that game properly sets game_over flag when conditions are met."""
    game = Game()
    
    # Test initial state
    assert game.game_over is False
    
    # Mock snake to simulate self collision
    with patch.object(game.snake, 'get_all_segments', return_value=[(100, 100), (120, 100), (100, 100)]):
        game.update()
        assert game.game_over is True


def test_score_increment():
    """Test that score increases when food is consumed."""
    game = Game()
    
    # Store initial score
    initial_score = game.score
    
    # Mock snake to simulate food collision
    with patch.object(game.snake, 'get_head_position', return_value=(0, 0)):
        with patch.object(game.food, 'get_position', return_value=(0, 0)):
            with patch.object(Collision, 'check_food_collision', return_value=True):
                game.update()
    
    # Score should increase by 10
    assert game.score == initial_score + 10