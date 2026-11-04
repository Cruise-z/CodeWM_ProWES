"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.initial_speed == 10
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert initial_head != new_head
    assert new_head == (120, 100)  # Moving right by 20 pixels


def test_food_generation():
    """Test food generation functionality."""
    # Arrange
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    initial_position = food.get_position()
    
    # Act
    new_position = food.generate_food()
    
    # Assert
    assert initial_position != new_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    # Position food at snake's head
    food.position = (100, 100)
    
    # Act
    collision_result = Collision.check_food_collision(snake, food)
    
    # Assert
    assert collision_result is True


def test_self_collision():
    """Test self-collision detection."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    # Create a snake that will collide with itself
    snake._segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    # Act
    collision_result = Collision.check_self_collision(snake)
    
    # Assert
    assert collision_result is True


def test_game_run_returns_string():
    """Test that run_game returns a string."""
    # Arrange
    game = Game()
    
    # Act
    result = game.run_game()
    
    # Assert
    assert isinstance(result, str)
    assert result in ["quit", "game_over"]