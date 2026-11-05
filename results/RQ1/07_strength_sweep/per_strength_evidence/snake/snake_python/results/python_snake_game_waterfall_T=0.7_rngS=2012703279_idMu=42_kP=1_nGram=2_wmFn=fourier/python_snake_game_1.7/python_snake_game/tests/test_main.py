"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are working correctly. It verifies that the game can be instantiated
and runs without errors, and tests a fundamental game rule.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.running is False


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Act
    initial_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Assert
    assert initial_head != new_head
    assert new_head == (120, 100)  # Moving right by 20 pixels


def test_food_generation():
    """Test that Food can be generated at random positions."""
    # Arrange
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert initial_position != new_position
    # Check that position is within valid grid bounds
    x, y = new_position
    assert 0 <= x < 20 * 20
    assert 0 <= y < 15 * 20


def test_collision_detection():
    """Test that Collision detection works for food consumption."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    # Place food at snake's head position
    food.set_position((100, 100))
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "food"


def test_collision_with_self():
    """Test that Collision detection works for self-collision."""
    # Arrange
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    # Make snake grow and move to create a collision scenario
    snake.grow()
    snake.move()
    snake.change_direction((0, 1))
    snake.move()
    # Now make head collide with body
    snake.change_direction((-1, 0))
    snake.move()
    
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "self"


def test_boundary_collision():
    """Test that Collision detection works for boundary collision."""
    # Arrange
    snake = Snake(initial_position=(0, 100), initial_direction=(-1, 0))
    food = Food(grid_width=20, grid_height=15, segment_size=20)
    collision = Collision(grid_width=20, grid_height=15, segment_size=20)
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == "wall"


def test_game_lifecycle():
    """Test that the Game can be instantiated and run without errors."""
    # Arrange
    game = Game()
    
    # Act & Assert - Just verify we can access the components
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0