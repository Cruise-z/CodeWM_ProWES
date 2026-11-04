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
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act & Assert: Test initial direction
    assert snake.direction == (1, 0)  # Should start moving right
    
    # Act: Move the snake
    snake.move()
    
    # Assert: Head should have moved one segment to the right
    expected_head = (120, 100)
    assert snake.head == expected_head
    
    # Act: Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    
    # Assert: Head should have moved one segment up
    expected_head = (120, 80)
    assert snake.head == expected_head


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    segment_size = 20
    food = Food(segment_size)
    screen_width = 800
    screen_height = 600
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    
    # Act
    food.generate_food(screen_width, screen_height, snake_segments)
    
    # Assert
    assert not food.is_eaten()
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0
    assert food.position not in snake_segments


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    collision = Collision()
    snake = Snake((100, 100))
    food = Food()
    food.position = (120, 100)  # Position one segment away
    
    # Act & Assert: No collision when snake doesn't eat food
    assert not collision.check_snake_food_collision(snake, food)
    
    # Act: Make snake eat food
    snake.grow()
    snake.move()
    
    # Assert: Snake head should now be at food position
    assert collision.check_snake_food_collision(snake, food)


def test_boundary_collision():
    """Test that boundary collision is detected correctly."""
    # Arrange
    collision = Collision()
    snake = Snake((0, 0))  # At top-left corner
    screen_width = 800
    screen_height = 600
    
    # Act & Assert: Collision at boundary
    assert collision.check_snake_boundary_collision(snake, screen_width, screen_height)
    
    # Arrange: Snake at valid position
    snake = Snake((100, 100))
    
    # Act & Assert: No collision at valid position
    assert not collision.check_snake_boundary_collision(snake, screen_width, screen_height)