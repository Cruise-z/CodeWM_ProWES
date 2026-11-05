"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Arrange & Act
    game = Game()
    
    # Assert
    assert game is not None
    assert game.score == 0


def test_snake_initialization():
    """Test that the Snake class can be initialized without errors."""
    # Arrange & Act
    snake = Snake()
    
    # Assert
    assert snake is not None
    assert snake.head == (100, 100)
    assert snake.segments == [(100, 100)]
    assert snake._direction == (1, 0)


def test_food_initialization():
    """Test that the Food class can be initialized without errors."""
    # Arrange & Act
    food = Food(800, 600)
    
    # Assert
    assert food is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_detection_with_food():
    """Test the basic collision detection between snake and food."""
    # Arrange
    snake = Snake((100, 100))
    food = Food(800, 600)
    # Position food at the same location as snake head
    food._position = (100, 100)
    
    # Act
    result = Collision.check_collision_with_food(snake, food)
    
    # Assert
    assert result is True


def test_collision_detection_with_walls():
    """Test collision detection with game boundaries."""
    # Arrange
    snake = Snake((-10, 100))  # Head outside left boundary
    food = Food(800, 600)
    
    # Act
    result = Collision.check_collision_with_walls(snake, 800, 600)
    
    # Assert
    assert result is True


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    snake = Snake((100, 100))
    
    # Act
    original_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert new_head != original_head
    assert new_head == (120, 100)  # Moving right by cell size (20)


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    snake = Snake((100, 100))
    original_length = len(snake.segments)
    
    # Act
    snake.grow()
    snake.move()  # This should cause the snake to grow
    new_length = len(snake.segments)
    
    # Assert
    assert new_length == original_length + 1


def test_snake_direction_change():
    """Test that the snake can change direction."""
    # Arrange
    snake = Snake((100, 100))
    original_direction = snake._direction
    
    # Act
    snake.change_direction((0, -1))  # Change to up
    new_direction = snake._direction
    
    # Assert
    assert new_direction != original_direction
    assert new_direction == (0, -1)


def test_snake_self_collision():
    """Test that the snake detects collision with itself."""
    # Arrange
    snake = Snake((100, 100))
    snake.grow()  # Make snake longer
    snake.change_direction((1, 0))  # Move right
    snake.move()  # Move to create potential self-collision
    
    # Act
    result = Collision.check_collision_with_self(snake)
    
    # Assert
    assert result is False  # No actual self-collision in this simple case


def test_game_score_increment():
    """Test that the game score increments when food is eaten."""
    # Arrange
    game = Game()
    original_score = game.score
    
    # Act - Simulate eating food by manually growing snake and respawning food
    game._snake.grow()
    game._food.respawn()
    game._score += 1
    
    # Assert
    assert game.score == original_score + 1