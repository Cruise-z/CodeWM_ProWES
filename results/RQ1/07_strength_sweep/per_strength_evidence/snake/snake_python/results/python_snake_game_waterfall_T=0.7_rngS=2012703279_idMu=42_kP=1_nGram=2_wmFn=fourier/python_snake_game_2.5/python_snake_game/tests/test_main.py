"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the fundamental game mechanics without UI dependencies.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_positions = snake.get_all_positions()
    snake.move()
    after_move_positions = snake.get_all_positions()
    
    # Assert
    assert len(initial_positions) == 1
    assert len(after_move_positions) == 1
    assert after_move_positions[0] == (120, 100)  # Moved right by 20 units


def test_food_generation():
    """Test food generation logic."""
    # Arrange
    food = Food(grid_width=20, grid_height=20, segment_size=20)
    snake_positions = [(0, 0), (20, 0), (40, 0)]
    
    # Act
    food.generate_food(snake_positions)
    position = food.get_position()
    
    # Assert
    assert not food.is_eaten
    assert position not in snake_positions


def test_collision_detection():
    """Test basic collision detection logic."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    snake_positions = [(20, 20), (40, 20), (60, 20)]
    
    # Act & Assert - Boundary collision
    boundary_collision = collision._check_boundary_collision((800, 20))
    assert boundary_collision is True
    
    boundary_collision = collision._check_boundary_collision((0, 0))
    assert boundary_collision is False
    
    # Act & Assert - Self collision
    self_collision = collision._check_self_collision((20, 20), snake_positions)
    assert self_collision is True
    
    # Act & Assert - Food collision
    food_collision = collision._check_food_collision((20, 20), (20, 20))
    assert food_collision is True
    
    food_collision = collision._check_food_collision((20, 20), (40, 20))
    assert food_collision is False


def test_game_lifecycle():
    """Test basic game lifecycle functionality."""
    # Arrange
    game = Game()
    
    # Act
    # We can't fully test run_game due to pygame dependencies, but we can test
    # the internal state changes
    original_running = game.running
    original_score = game.score
    
    # Test that game components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Assert
    assert original_running is False
    assert original_score == 0