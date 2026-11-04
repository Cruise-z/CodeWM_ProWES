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
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    game = Game(screen_width, screen_height, grid_width, grid_height, segment_size)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act
    original_head = snake.head
    snake.move()
    
    # Assert
    assert snake.head != original_head
    assert snake.head == (120, 100)  # Should move right by segment_size


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    original_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert original_position != new_position
    # Check that position is within grid bounds
    x, y = new_position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Create a snake at the origin
    snake = Snake((0, 0), segment_size)
    
    # Create food at the same position as snake head
    food = Food(grid_width, grid_height, segment_size)
    food.position = (0, 0)
    
    # Act & Assert
    assert collision.check_food_collision(snake, food) is True
    
    # Create snake at boundary
    boundary_snake = Snake((0, 0), segment_size)
    assert collision.check_boundary_collision(boundary_snake) is False
    
    # Create snake at out of bounds position
    out_of_bounds_snake = Snake((-10, 0), segment_size)
    assert collision.check_boundary_collision(out_of_bounds_snake) is True


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Arrange
    game = Game()
    
    # Create a snake that will hit the boundary
    game.snake = Snake((0, 0), game.segment_size)
    game.snake.direction = (-1, 0)  # Move left to hit boundary
    
    # Act
    game.update()
    
    # Assert
    assert game.game_over is True


def test_score_increases_when_eating_food():
    """Test that score increases when snake eats food."""
    # Arrange
    game = Game()
    
    # Set up a scenario where snake eats food
    game.snake = Snake((0, 0), game.segment_size)
    game.food.position = (0, 0)  # Place food at snake head
    
    # Store initial score
    initial_score = game.score
    
    # Act
    game.update()
    
    # Assert
    assert game.score == initial_score + 10


def test_main_function_runs_without_error():
    """Test that the main function can be called without errors (basic runtime test)."""
    # This test mainly ensures that the imports work and basic setup doesn't break
    # Since we're not actually running the game, we just verify the components exist
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None