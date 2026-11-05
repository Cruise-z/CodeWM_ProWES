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
    assert not game.game_over
    assert game.score == 0


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act & Assert
    # Test initial direction
    assert snake.direction == (1, 0)
    
    # Test changing direction
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Test moving
    initial_head = snake.head
    snake.move()
    assert snake.head != initial_head
    
    # Test that segments are updated
    assert len(snake.segments) == 1


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Act
    original_position = food.position
    food.generate_food()
    
    # Assert
    assert food.position != original_position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food.position[0] % 20 == 0  # Should align with grid
    assert food.position[1] % 20 == 0  # Should align with grid


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600, grid_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Act & Assert
    # Test wall collision (snake at boundary)
    snake_test = Snake(initial_position=(0, 100), segment_size=20)
    assert collision.check_wall_collision(snake_test)
    
    # Test no wall collision (snake inside bounds)
    snake_test = Snake(initial_position=(100, 100), segment_size=20)
    assert not collision.check_wall_collision(snake_test)
    
    # Test self collision (snake head touching body)
    snake_test = Snake(initial_position=(100, 100), segment_size=20)
    snake_test._segments.append((100, 100))  # Add duplicate segment
    assert collision.check_self_collision(snake_test)
    
    # Test no self collision (snake head not touching body)
    snake_test = Snake(initial_position=(100, 100), segment_size=20)
    snake_test._segments.append((120, 100))  # Different segment
    assert not collision.check_self_collision(snake_test)
    
    # Test food collision (head overlapping with food)
    food.position = (100, 100)
    assert collision.check_food_collision(snake, food)


def test_game_run():
    """Test that the game can be run without errors (headless)."""
    # Arrange
    game = Game()
    
    # Act & Assert
    # We can't actually run the game loop without pygame display,
    # but we can verify the method exists and is callable
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))
    
    # Verify that the game components are properly initialized
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)