"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the specified protocol.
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
    assert game.running is False
    assert game.score == 0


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
    expected_head = (120, 100)  # Moving right by segment_size
    assert snake.head == expected_head
    assert len(snake.segments) == 1  # Should still have one segment


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Given
    grid_size = (20, 20)
    segment_size = 20
    food = Food(grid_size=grid_size, segment_size=segment_size)
    
    # When
    original_position = food.position
    food._generate_food()
    
    # Then
    # Position should be within grid bounds
    assert 0 <= food.position[0] < grid_size[0] * segment_size
    assert 0 <= food.position[1] < grid_size[1] * segment_size
    # Should have changed position
    assert food.position != original_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Given
    screen_size = (800, 600)
    segment_size = 20
    collision = Collision(screen_size=screen_size, segment_size=segment_size)
    
    # When
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Then
    assert collision.check_collision(snake_head, food_position) is True
    
    # Test with different positions
    snake_head = (100, 100)
    food_position = (120, 100)
    assert collision.check_collision(snake_head, food_position) is False


def test_game_wiring():
    """Test basic runtime wiring by running game briefly."""
    # Given
    game = Game()
    
    # When & Then - Just verify we can create the game object without errors
    # This test ensures the core modules can be imported and wired together correctly
    assert game is not None
    assert hasattr(game, 'snake')
    assert hasattr(game, 'food')
    assert hasattr(game, 'collision')
    assert hasattr(game, 'running')
    assert hasattr(game, 'score')