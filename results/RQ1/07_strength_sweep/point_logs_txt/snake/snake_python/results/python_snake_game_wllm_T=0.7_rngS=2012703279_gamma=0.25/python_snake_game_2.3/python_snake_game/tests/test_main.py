"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring compliance with the protocol.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    grid_size = (20, 20)
    initial_position = (100, 100)
    
    # Act
    game = Game(grid_size, initial_position)
    
    # Assert
    assert game.score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert not game._game_over


def test_snake_movement():
    """Test that the Snake class moves correctly."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.move()
    
    # Assert
    assert snake.head == (11, 10)  # Should move right by default
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that the Snake class grows when instructed."""
    # Arrange
    initial_position = (10, 10)
    snake = Snake(initial_position)
    
    # Act
    snake.grow()
    snake.move()
    
    # Assert
    assert len(snake.segments) == 2  # Should have grown
    assert snake.head == (11, 10)  # Head should have moved


def test_food_generation():
    """Test that the Food class generates food at valid positions."""
    # Arrange
    grid_size = (20, 20)
    food = Food(grid_size)
    
    # Act
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert old_position != new_position
    assert 0 <= new_position[0] < grid_size[0]
    assert 0 <= new_position[1] < grid_size[1]


def test_collision_detection():
    """Test that the Collision class correctly detects collisions."""
    # Arrange
    grid_size = (20, 20)
    collision = Collision(grid_size)
    snake = Snake((5, 5))
    food = Food(grid_size)
    
    # Act & Assert - Wall collision
    wall_collision = collision.check_wall_collision((-1, 5))
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((25, 5))
    assert wall_collision is True
    
    wall_collision = collision.check_wall_collision((5, 5))
    assert wall_collision is False
    
    # Act & Assert - Self collision
    snake.change_direction((1, 0))
    snake.move()  # Move right
    snake.change_direction((0, 1))
    snake.move()  # Move down
    snake.change_direction((-1, 0))
    snake.move()  # Move left - this should cause self collision
    
    self_collision = collision.check_self_collision(snake)
    assert self_collision is True
    
    # Act & Assert - Food collision
    food.position = snake.head
    food_collision = collision.check_food_collision(snake, food)
    assert food_collision is True


def test_game_over_conditions():
    """Test that the game properly detects game over conditions."""
    # Arrange
    game = Game()
    
    # Act & Assert - Wall collision
    game._snake = Snake((0, 10))  # Start at left edge
    game._snake.change_direction((-1, 0))  # Move left
    game._update_game_state()
    assert game._game_over is True
    
    # Reset game state
    game = Game()
    
    # Act & Assert - Self collision (simple case)
    game._snake = Snake((10, 10))
    game._snake.change_direction((1, 0))
    game._snake.move()
    game._snake.change_direction((0, 1))
    game._snake.move()
    game._snake.change_direction((-1, 0))
    game._snake.move()  # This creates a self collision
    game._update_game_state()
    assert game._game_over is True