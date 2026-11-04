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
    final_length = len(snake.get_all_positions())
    
    # Assert
    assert initial_length == 1
    assert final_length == 2


def test_food_generation():
    """Test that food can be generated at valid positions."""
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
    assert 0 <= initial_position[0] < grid_width * segment_size
    assert 0 <= initial_position[1] < grid_height * segment_size
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert
    # Test boundary collision with snake at edge
    snake_at_edge = Snake((0, 0), segment_size)
    assert collision.check_snake_boundary_collision(snake_at_edge) == True
    
    # Test boundary collision with snake inside bounds
    snake_inside = Snake((100, 100), segment_size)
    assert collision.check_snake_boundary_collision(snake_inside) == False


def test_game_run():
    """Test that the game can be run without errors (headless test)."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Act & Assert
    # This test just verifies that the run_game method can be called
    # and returns the expected result without crashing
    result = game.run_game()
    assert result == "game_over"