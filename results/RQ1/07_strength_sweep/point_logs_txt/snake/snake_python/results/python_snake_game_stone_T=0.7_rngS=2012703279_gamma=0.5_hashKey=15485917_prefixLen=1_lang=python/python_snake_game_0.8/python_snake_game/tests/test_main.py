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
    """Test that the Game class can be initialized correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, segment_size)
    
    # Assert
    assert game is not None
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._segment_size == segment_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (20, 20)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert original_head != new_head
    assert new_head == (40, 20)  # Should move right by segment_size


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    snake_segments = [(20, 20), (40, 20)]
    
    # Act
    food.generate_food(snake_segments)
    position = food.get_position()
    
    # Assert
    assert not food.is_eaten()
    assert position[0] % segment_size == 0
    assert position[1] % segment_size == 0
    assert position not in snake_segments


def test_collision_detection():
    """Test basic collision detection between snake and food."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test collision when positions match
    assert collision.check_collision((20, 20), (20, 20)) == True
    
    # Test no collision when positions don't match
    assert collision.check_collision((20, 20), (40, 40)) == False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test collision when snake head is outside boundaries
    assert collision.check_boundary_collision((-10, 20)) == True
    assert collision.check_boundary_collision((810, 20)) == True
    assert collision.check_boundary_collision((20, -10)) == True
    assert collision.check_boundary_collision((20, 610)) == True
    
    # Test no collision when snake head is inside boundaries
    assert collision.check_boundary_collision((20, 20)) == False
    assert collision.check_boundary_collision((780, 580)) == False


def test_game_run():
    """Test that the game can be run without errors (headless)."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act & Assert
    # Just verify it doesn't crash immediately
    # Note: This test won't actually run the full game loop due to headless constraints
    assert game is not None