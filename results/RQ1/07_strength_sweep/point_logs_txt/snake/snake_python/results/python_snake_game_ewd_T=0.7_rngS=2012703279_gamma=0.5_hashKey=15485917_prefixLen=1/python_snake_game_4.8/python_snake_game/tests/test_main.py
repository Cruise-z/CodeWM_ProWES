"""
Protocol test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the game components without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(800, 600, 20)
    
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_size == 20
    assert game._game_over is False
    assert game._score == 0


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake((100, 100), 3)
    
    assert snake is not None
    assert len(snake.body) == 3
    assert snake.head == (100, 100)


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(800, 600, 20)
    
    assert food is not None
    assert food.position is not None


def test_collision_with_walls():
    """Test wall collision detection."""
    # Test collision with left wall
    assert Collision.check_collision_with_walls((0, 100), 800, 600, 20) is True
    
    # Test collision with top wall
    assert Collision.check_collision_with_walls((100, 0), 800, 600, 20) is True
    
    # Test collision with right wall
    assert Collision.check_collision_with_walls((800, 100), 800, 600, 20) is True
    
    # Test collision with bottom wall
    assert Collision.check_collision_with_walls((100, 600), 800, 600, 20) is True
    
    # Test no collision
    assert Collision.check_collision_with_walls((100, 100), 800, 600, 20) is False


def test_collision_with_food():
    """Test food collision detection."""
    # Test collision
    assert Collision.check_collision_with_food((100, 100), (100, 100)) is True
    
    # Test no collision
    assert Collision.check_collision_with_food((100, 100), (200, 200)) is False


def test_collision_with_self():
    """Test self collision detection."""
    # Test no collision (empty body)
    assert Collision.check_collision_with_self([]) is False
    
    # Test no collision (single segment)
    assert Collision.check_collision_with_self([(100, 100)]) is False
    
    # Test no collision (two segments, different positions)
    assert Collision.check_collision_with_self([(100, 100), (120, 100)]) is False
    
    # Test collision (head overlapping with body)
    assert Collision.check_collision_with_self([(100, 100), (120, 100), (100, 100)]) is True


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake((100, 100), 3)
    original_body = snake.body.copy()
    
    # Move the snake
    snake.move()
    
    # Check that the body has shifted
    assert len(snake.body) == 3
    assert snake.head == (120, 100)  # Should have moved right by grid_size


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake((100, 100), 3)
    original_length = len(snake.body)
    
    # Grow the snake
    snake.grow()
    
    # Check that the body has grown
    assert len(snake.body) == original_length + 1
    assert snake.body[-1] == snake.body[-2]  # Last segment should be at previous last position


def test_snake_direction_change():
    """Test snake direction changing logic."""
    snake = Snake((100, 100), 3)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Change direction to down
    snake.change_direction((0, 1))
    assert snake._direction == (0, 1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, -1))
    assert snake._direction == (0, 1)


def test_food_generation():
    """Test food generation logic."""
    food = Food(800, 600, 20)
    original_position = food.position
    
    # Generate new food
    food._generate_food()
    
    # Check that position changed
    assert food.position != original_position


def test_game_over_condition():
    """Test game over condition handling."""
    game = Game(800, 600, 20)
    
    # Mock the snake head to be at a position that causes wall collision
    with patch.object(game._snake, 'head', (800, 300)):
        game._update()
        assert game._game_over is True


def test_score_increase():
    """Test score increase when snake eats food."""
    game = Game(800, 600, 20)
    
    # Mock the snake head to be at food position
    with patch.object(game._food, 'position', (400, 300)):
        with patch.object(game._snake, 'head', (400, 300)):
            original_score = game._score
            game._update()
            assert game._score == original_score + 10