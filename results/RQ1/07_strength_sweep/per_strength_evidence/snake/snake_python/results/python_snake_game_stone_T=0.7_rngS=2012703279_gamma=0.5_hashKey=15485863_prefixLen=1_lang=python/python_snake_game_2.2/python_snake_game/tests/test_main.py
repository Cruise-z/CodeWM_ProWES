"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that Game initializes correctly with default values."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20


def test_snake_initialization():
    """Test that Snake initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    assert snake.head == initial_pos
    assert len(snake.body) == 1
    assert snake.direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that Food initializes correctly."""
    food = Food(40, 30)
    
    assert food.position is not None


def test_collision_initialization():
    """Test that Collision initializes correctly."""
    collision = Collision(40, 30)
    
    assert collision._grid_width == 40
    assert collision._grid_height == 30
    assert collision._segment_size == 20


def test_snake_movement():
    """Test that Snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    # Store original head position
    original_head = snake.head
    
    # Move snake
    snake.move()
    
    # Head should have moved one segment size to the right (default direction)
    expected_head = (original_head[0] + snake.get_segment_size(), original_head[1])
    assert snake.head == expected_head


def test_snake_growth():
    """Test that Snake grows when grow() is called."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos)
    
    initial_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Length should increase by 1
    assert len(snake.body) == initial_length + 1


def test_food_generation_not_colliding():
    """Test that Food generates a position not colliding with snake."""
    snake_body = [(100, 100), (80, 100), (60, 100)]  # Three segment snake
    food = Food(40, 30)
    
    # Generate food ensuring it doesn't collide with snake
    food.generate_food(snake_body)
    
    # Food position should not be in snake body
    assert food.position not in snake_body


def test_wall_collision_detection():
    """Test that Collision correctly detects wall collisions."""
    collision = Collision(40, 30)
    
    # Test position inside bounds - should not collide
    inside_position = (100, 100)
    assert collision.check_wall_collision(inside_position) is False
    
    # Test position outside bounds - should collide
    outside_position = (-10, 100)
    assert collision.check_wall_collision(outside_position) is True


def test_self_collision_detection():
    """Test that Collision correctly detects self collisions."""
    collision = Collision(40, 30)
    snake_body = [(100, 100), (80, 100), (60, 100), (80, 100)]  # Head collides with body
    
    assert collision.check_self_collision(snake_body) is True


def test_food_collision_detection():
    """Test that Collision correctly detects food collisions."""
    collision = Collision(40, 30)
    snake_head = (100, 100)
    food_position = (100, 100)
    
    assert collision.check_food_collision(snake_head, food_position) is True


def test_game_over_state():
    """Test that Game properly sets game over state."""
    game = Game()
    
    # Simulate a wall collision that should end the game
    with patch.object(game._collision, 'check_wall_collision', return_value=True):
        game._update()
        
    assert game.game_over is True


def test_score_increment():
    """Test that Game correctly increments score when food is eaten."""
    game = Game()
    
    # Mock the food position to match snake head
    with patch.object(game._collision, 'check_food_collision', return_value=True):
        with patch.object(game._food, 'position', (400, 300)):
            with patch.object(game._snake, 'head', (400, 300)):
                with patch.object(game._snake, 'body', [(400, 300)]):
                    game._update()
    
    # Score should be incremented by 10
    assert game.score == 10