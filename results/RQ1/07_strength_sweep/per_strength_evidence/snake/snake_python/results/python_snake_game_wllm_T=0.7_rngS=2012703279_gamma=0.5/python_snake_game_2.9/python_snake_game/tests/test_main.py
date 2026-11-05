"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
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
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # When
    snake.move()
    
    # Then
    expected_head_position = (120, 100)  # Moved right by segment_size
    assert snake.get_head_position() == expected_head_position


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Given
    grid_size = (20, 20)
    segment_size = 20
    food = Food(grid_size=grid_size, segment_size=segment_size)
    
    # When
    food.generate_food()
    
    # Then
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    assert position[0] % segment_size == 0
    assert position[1] % segment_size == 0
    assert 0 <= position[0] < grid_size[0] * segment_size
    assert 0 <= position[1] < grid_size[1] * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with food
    snake_positions = [(100, 100)]
    food_position = (100, 100)
    
    # When
    result = collision.check_collision(snake_positions, food_position)
    
    # Then
    assert result is True
    
    # Test no collision with food
    food_position = (120, 100)
    result = collision.check_collision(snake_positions, food_position)
    assert result is False


def test_snake_growth():
    """Test that snake grows when eating food."""
    # Given
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position=initial_position, segment_size=segment_size)
    
    # When
    initial_length = len(snake.get_all_positions())
    snake.grow()
    final_length = len(snake.get_all_positions())
    
    # Then
    assert final_length == initial_length + 1


def test_wall_collision():
    """Test wall collision detection."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # Test collision with left wall
    snake_positions = [(-20, 100)]  # Head position beyond left wall
    
    # When
    result = collision.check_wall_collision(snake_positions)
    
    # Then
    assert result is True
    
    # Test no collision with wall
    snake_positions = [(100, 100)]
    result = collision.check_wall_collision(snake_positions)
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    # Given
    segment_size = 20
    snake = Snake(initial_position=(100, 100), segment_size=segment_size)
    
    # Add some body segments
    snake.segments.extend([(80, 100), (60, 100)])
    
    # Move snake so head hits body
    snake.change_direction((1, 0))  # Move right
    snake.move()  # This should cause self collision
    
    # When
    collision = Collision()
    result = collision.check_self_collision(snake.get_all_positions())
    
    # Then
    assert result is True