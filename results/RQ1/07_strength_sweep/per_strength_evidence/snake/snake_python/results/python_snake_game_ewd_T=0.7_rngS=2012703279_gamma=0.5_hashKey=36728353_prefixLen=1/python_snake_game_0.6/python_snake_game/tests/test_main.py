"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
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
    grid_size = 20
    
    # Act
    game = Game(screen_width, screen_height, grid_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_size == grid_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    grid_size = 20
    snake = Snake(initial_position, grid_size)
    
    # Act
    initial_segments = snake.get_all_positions()
    snake.move()
    after_move_segments = snake.get_all_positions()
    
    # Assert
    assert len(initial_segments) == 1
    assert len(after_move_segments) == 1
    assert initial_segments[0] == initial_position
    # After moving right (default direction), position should be (120, 100)
    assert after_move_segments[0] == (initial_position[0] + grid_size, initial_position[1])


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_size = 20
    screen_width = 800
    screen_height = 600
    food = Food(grid_size, screen_width, screen_height)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2
    # Positions should be within screen bounds and aligned to grid
    assert 0 <= initial_position[0] < screen_width
    assert 0 <= initial_position[1] < screen_height
    assert initial_position[0] % grid_size == 0
    assert initial_position[1] % grid_size == 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    grid_size = 20
    collision = Collision(screen_width, screen_height, grid_size)
    
    # Act & Assert
    # Test boundary collision
    boundary_collision = collision.check_boundary_collision((-10, 100))
    assert boundary_collision is True
    
    boundary_collision = collision.check_boundary_collision((100, -10))
    assert boundary_collision is True
    
    boundary_collision = collision.check_boundary_collision((screen_width, 100))
    assert boundary_collision is True
    
    boundary_collision = collision.check_boundary_collision((100, screen_height))
    assert boundary_collision is True
    
    # Test non-boundary collision
    boundary_collision = collision.check_boundary_collision((100, 100))
    assert boundary_collision is False
    
    # Test food collision
    food_collision = collision.check_food_collision((100, 100), (100, 100))
    assert food_collision is True
    
    food_collision = collision.check_food_collision((100, 100), (120, 100))
    assert food_collision is False
    
    # Test self collision
    self_collision = collision.check_self_collision((100, 100), [(100, 100)])
    assert self_collision is True
    
    self_collision = collision.check_self_collision((100, 100), [(120, 100)])
    assert self_collision is False


def test_game_integration():
    """Test integration of core game components."""
    # Arrange
    game = Game()
    
    # Act
    # Test that we can access all required components
    snake = game.snake
    food = game.food
    collision = game.collision
    
    # Assert
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)
    
    # Test that snake starts with one segment
    initial_segments = snake.get_all_positions()
    assert len(initial_segments) == 1
    assert initial_segments[0] == (100, 100)
    
    # Test that food is generated
    food_position = food.get_position()
    assert isinstance(food_position, tuple)
    assert len(food_position) == 2