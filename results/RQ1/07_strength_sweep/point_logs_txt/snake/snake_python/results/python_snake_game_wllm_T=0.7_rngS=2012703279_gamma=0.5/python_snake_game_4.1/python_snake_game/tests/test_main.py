"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    # Given
    screen_size = (800, 600)
    initial_snake_position = (100, 100)
    segment_size = 20
    
    # When
    game = Game(
        screen_size=screen_size,
        initial_snake_position=initial_snake_position,
        segment_size=segment_size
    )
    
    # Then
    assert game.screen_size == screen_size
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # When
    original_head = snake.head
    snake.move()
    
    # Then
    expected_head = (original_head[0] + segment_size, original_head[1])
    assert snake.head == expected_head


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    food = Food(
        grid_size=(screen_size[0] // segment_size, screen_size[1] // segment_size),
        segment_size=segment_size
    )
    
    # When
    original_position = food.position
    food._generate_food()
    
    # Then
    assert food.position != original_position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with food
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # When
    result = collision.check_collision(snake_head, food_position)
    
    # Then
    assert result is True
    
    # Test no collision with food
    food_position = (120, 100)
    
    # When
    result = collision.check_collision(snake_head, food_position)
    
    # Then
    assert result is False


def test_wall_collision():
    """Test wall collision detection."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with left wall
    snake_head = (-10, 100)
    
    # When
    result = collision.check_wall_collision(snake_head)
    
    # Then
    assert result is True
    
    # Test no collision with wall
    snake_head = (100, 100)
    
    # When
    result = collision.check_wall_collision(snake_head)
    
    # Then
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Create snake segments where head would collide with body
    snake_head = (100, 100)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    # When
    result = collision.check_self_collision(snake_head, snake_segments)
    
    # Then
    assert result is True
    
    # Test no collision
    snake_head = (120, 100)
    
    # When
    result = collision.check_self_collision(snake_head, snake_segments)
    
    # Then
    assert result is False


def test_game_integration():
    """Test integration of core game components."""
    # Given
    game = Game()
    
    # When
    # Verify that the game has all required components
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Then
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test that snake starts with one segment
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    
    # Test that food is generated
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Test that collision detector is configured
    assert collision.screen_size == game.screen_size
    assert collision.segment_size == game.segment_size