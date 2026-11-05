"""
Protocol test for the Python Snake Game.

This module contains the minimal automated test that verifies
the basic runtime wiring and one small core rule of the game.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    # Given
    screen_size = (800, 600)
    initial_position = (100, 100)
    segment_size = 20
    
    # When
    game = Game(
        screen_size=screen_size,
        initial_snake_position=initial_position,
        segment_size=segment_size
    )
    
    # Then
    assert game.screen_size == screen_size
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.running is False


def test_snake_movement():
    """Test that the snake moves correctly in a given direction."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # When
    original_segments = snake.segments
    snake.move()
    
    # Then
    expected_head = (120, 100)  # Moving right by segment_size
    assert snake.head == expected_head
    assert len(snake.segments) == len(original_segments)
    assert snake.segments[0] == expected_head


def test_food_generation():
    """Test that food is generated at a non-overlapping position."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    food = Food(
        grid_size=(screen_size[0] // segment_size, screen_size[1] // segment_size),
        segment_size=segment_size
    )
    snake_segments = [(100, 100), (80, 100), (60, 100)]  # Snake occupying some positions
    
    # When
    food.generate_food(snake_segments)
    
    # Then
    assert not food.is_eaten()
    assert food.position not in snake_segments
    # Verify it's within the grid bounds
    grid_width, grid_height = food.grid_size
    pos_x, pos_y = food.position
    assert 0 <= pos_x < grid_width * segment_size
    assert 0 <= pos_y < grid_height * segment_size


def test_collision_detection():
    """Test collision detection between snake and walls."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # When
    # Test collision with left wall
    result_left = collision.check_wall_collision((-10, 100))
    # Test collision with top wall
    result_top = collision.check_wall_collision((100, -10))
    # Test collision with right wall
    result_right = collision.check_wall_collision((810, 100))
    # Test collision with bottom wall
    result_bottom = collision.check_wall_collision((100, 610))
    # Test no collision (inside bounds)
    result_inside = collision.check_wall_collision((100, 100))
    
    # Then
    assert result_left is True
    assert result_top is True
    assert result_right is True
    assert result_bottom is True
    assert result_inside is False


def test_basic_runtime_wiring():
    """Test basic runtime wiring by creating objects and calling their methods."""
    # Given
    game = Game()
    
    # When
    # These calls should not raise exceptions
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Then
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test that snake can move without error
    original_segments = snake.segments
    snake.move()
    assert snake.segments != original_segments  # Should have moved
    
    # Test that food can be generated without error
    food.generate_food(snake.segments)
    assert not food.is_eaten() or food.is_eaten()  # Either way, should not crash
    
    # Test that collision works
    result = collision.check_wall_collision((100, 100))
    assert isinstance(result, bool)