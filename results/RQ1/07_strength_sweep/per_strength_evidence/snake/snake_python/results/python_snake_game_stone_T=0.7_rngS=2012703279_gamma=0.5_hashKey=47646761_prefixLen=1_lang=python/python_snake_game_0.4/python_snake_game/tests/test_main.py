"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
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
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert new_head == (original_head[0] + segment_size, original_head[1])


def test_food_generation():
    """Test that food can be generated and positioned correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert len(initial_position) == 2
    assert initial_position[0] % segment_size == 0
    assert initial_position[1] % segment_size == 0
    assert 0 <= initial_position[0] < grid_width * segment_size
    assert 0 <= initial_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Act & Assert
    # Test wall collision
    wall_collision_result = collision.check_collision(
        (-10, 100), [], (200, 200)
    )
    assert wall_collision_result["head_wall_collision"] is True
    
    # Test no collision
    no_collision_result = collision.check_collision(
        (100, 100), [(100, 100), (80, 100)], (200, 200)
    )
    assert no_collision_result["head_wall_collision"] is False
    assert no_collision_result["head_self_collision"] is True
    assert no_collision_result["food_collision"] is False


def test_game_integration():
    """Test integration between core game components."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act
    # Simulate one game update
    game.update()
    
    # Assert
    # The game should not be over after one update
    assert game.game_over is False
    
    # The snake should have moved
    assert len(game.snake.get_segments()) >= 1
    
    # Food should have been generated (at least once)
    assert game.food.get_position() is not None