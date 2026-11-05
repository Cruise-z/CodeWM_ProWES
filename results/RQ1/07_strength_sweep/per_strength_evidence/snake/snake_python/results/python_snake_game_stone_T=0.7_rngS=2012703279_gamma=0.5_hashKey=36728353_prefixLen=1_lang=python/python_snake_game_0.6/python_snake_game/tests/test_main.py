"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game mechanics work as expected.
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
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Assert
    assert original_head == (100, 100)
    assert new_head == (120, 100)  # Should move right by segment_size


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    initial_length = len(snake.get_all_positions())
    snake.grow()
    new_length = len(snake.get_all_positions())
    
    # Assert
    assert initial_length == 1
    assert new_length == 2


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test wall collision
    assert collision.check_wall_collision((-10, 100)) == True
    assert collision.check_wall_collision((810, 100)) == True
    assert collision.check_wall_collision((100, -10)) == True
    assert collision.check_wall_collision((100, 610)) == True
    assert collision.check_wall_collision((100, 100)) == False
    
    # Test food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position) == True
    
    food_position = (120, 100)
    assert collision.check_food_collision(snake_head, food_position) == False
    
    # Test self collision
    body_positions = [(90, 100), (80, 100), (70, 100)]
    assert collision.check_self_collision(snake_head, body_positions) == False
    
    body_positions = [(90, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision(snake_head, body_positions) == True


def test_runtime_wiring():
    """Test that the main entry point can be called without errors."""
    # This test verifies that the runtime wiring works
    # We don't actually run the game, just ensure imports work
    try:
        # These imports should work without error
        from python_snake_game import Game, Snake, Food, Collision
        assert True
    except ImportError as e:
        assert False, f"Import failed: {e}"