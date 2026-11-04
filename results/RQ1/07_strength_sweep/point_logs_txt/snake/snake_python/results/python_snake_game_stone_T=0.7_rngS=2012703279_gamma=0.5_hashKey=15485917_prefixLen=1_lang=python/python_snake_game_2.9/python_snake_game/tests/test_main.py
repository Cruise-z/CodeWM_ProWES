"""
Protocol-level test for the Python Snake Game.

This test file ensures that the basic runtime wiring and core game rules work correctly.
It tests the integration between the main modules without requiring a graphical environment.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    cell_size = 20
    
    # Act
    game = Game(screen_width, screen_height, cell_size)
    
    # Assert
    assert game._screen_width == screen_width
    assert game._screen_height == screen_height
    assert game._cell_size == cell_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over == False
    assert game._score == 0


def test_snake_movement():
    """Test that the Snake can move correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position, initial_length=3)
    
    # Act
    original_segments = snake.segments
    snake.move()
    new_segments = snake.segments
    
    # Assert
    assert len(original_segments) == 3
    assert len(new_segments) == 3
    assert new_segments[0] == (120, 100)  # Head moves right
    assert new_segments[1] == (100, 100)  # Second segment follows head
    assert new_segments[2] == (80, 100)   # Third segment follows second


def test_snake_growth():
    """Test that the Snake can grow correctly."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position, initial_length=3)
    
    # Act
    original_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    
    # Assert
    assert original_length == 3
    assert new_length == 4
    assert snake.segments[-1] == (100, 100)  # Tail should be at the same position as the last segment before growth


def test_food_generation():
    """Test that the Food can generate a new position."""
    # Arrange
    screen_width = 800
    screen_height = 600
    cell_size = 20
    food = Food(screen_width, screen_height, cell_size)
    original_position = food.position
    
    # Act
    food.generate_food()
    new_position = food.position
    
    # Assert
    assert original_position != new_position
    assert 0 <= new_position[0] < screen_width
    assert 0 <= new_position[1] < screen_height
    assert new_position[0] % cell_size == 0
    assert new_position[1] % cell_size == 0


def test_collision_detection_with_food():
    """Test that Collision can detect when snake eats food."""
    # Arrange
    snake = Snake((100, 100), initial_length=1)
    food = Food(800, 600, 20)
    food._position = (100, 100)  # Place food at snake head position
    collision = Collision()
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == True


def test_collision_detection_without_food():
    """Test that Collision does not detect collision when snake is not eating food."""
    # Arrange
    snake = Snake((100, 100), initial_length=1)
    food = Food(800, 600, 20)
    food._position = (120, 100)  # Place food away from snake head
    collision = Collision()
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result == False


def test_self_collision_detection():
    """Test that Collision can detect when snake collides with itself."""
    # Arrange
    snake = Snake((100, 100), initial_length=3)
    # Move snake so it will collide with itself
    snake.change_direction((1, 0))  # Move right
    snake.move()
    snake.change_direction((0, 1))  # Move down
    snake.move()
    snake.change_direction((-1, 0))  # Move left
    snake.move()
    collision = Collision()
    
    # Act
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result == True


def test_no_self_collision_when_not_colliding():
    """Test that Collision does not detect self-collision when snake is not colliding."""
    # Arrange
    snake = Snake((100, 100), initial_length=3)
    collision = Collision()
    
    # Act
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result == False


def test_game_over_on_self_collision():
    """Test that game sets game_over flag when snake collides with itself."""
    # Arrange
    game = Game()
    # Set up a snake that will collide with itself
    game._snake = Snake((100, 100), initial_length=3)
    game._snake.change_direction((1, 0))
    game._snake.move()
    game._snake.change_direction((0, 1))
    game._snake.move()
    game._snake.change_direction((-1, 0))
    game._snake.move()
    
    # Act
    game._update()
    
    # Assert
    assert game._game_over == True


def test_score_increase_when_eating_food():
    """Test that score increases when snake eats food."""
    # Arrange
    game = Game()
    game._snake = Snake((100, 100), initial_length=1)
    game._food._position = (100, 100)  # Place food at snake head position
    
    # Act
    original_score = game._score
    game._update()
    new_score = game._score
    
    # Assert
    assert original_score == 0
    assert new_score == 10


def test_restart_game():
    """Test that the game can restart correctly."""
    # Arrange
    game = Game()
    game._game_over = True
    game._score = 100
    game._snake = Snake((100, 100), initial_length=1)
    game._food._position = (120, 100)
    
    # Act
    game._restart_game()
    
    # Assert
    assert game._game_over == False
    assert game._score == 0
    assert len(game._snake.segments) == 3  # Default initial length
    assert game._snake.head == (400, 300)  # Default initial position
    assert game._food.position != (120, 100)  # Food should have moved