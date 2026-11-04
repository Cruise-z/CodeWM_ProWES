"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game functionality.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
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
    """Test that the snake moves correctly."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert initial_head != new_head
    assert new_head == (120, 100)  # Moving right by segment_size


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_segments = snake.segments
    snake.grow()
    new_segments = snake.segments
    
    # Assert
    assert len(new_segments) == len(initial_segments) + 1
    assert new_segments[-1] == initial_segments[-1]  # New segment at tail


def test_food_generation():
    """Test that food generates at valid positions."""
    # Arrange
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Act
    initial_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert initial_position != new_position
    # Check that position is within valid grid bounds
    assert 0 <= new_position[0] < 800  # screen_width
    assert 0 <= new_position[1] < 600  # screen_height


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    collision = Collision(screen_width=800, screen_height=600, segment_size=20)
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_width=40, grid_height=30, segment_size=20)
    
    # Act & Assert
    # Test collision with food (should be false initially)
    assert not collision.check_collision(snake, food)
    
    # Test boundary collision (should be false initially)
    assert not collision.check_boundary_collision(snake)
    
    # Test self collision (should be false initially)
    assert not collision.check_self_collision(snake)


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game."""
    # Arrange
    pygame.init()
    
    # Act
    game = Game()
    
    # Assert
    assert isinstance(game, Game)
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    
    # Cleanup
    pygame.quit()