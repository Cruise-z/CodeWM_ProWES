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
    initial_speed = 10
    
    # Act
    game = Game(screen_width, screen_height, segment_size, initial_speed)
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.segment_size == segment_size
    assert game.initial_speed == initial_speed
    assert game.score == 0
    assert game.game_over is False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    
    # Act
    snake = Snake(initial_position, segment_size)
    
    # Assert
    assert snake.segment_size == segment_size
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_position
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    
    # Act
    food = Food(grid_width, grid_height, segment_size)
    
    # Assert
    assert food.segment_size == segment_size
    assert food.grid_width == grid_width
    assert food.grid_height == grid_height
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert isinstance(food.rect, pygame.Rect)


def test_collision_detection_no_collision():
    """Test collision detection when no collision occurs."""
    # Arrange
    snake = Snake((100, 100))
    food = Food(40, 30, 20)
    screen_width = 800
    screen_height = 600
    
    # Act
    collision_result = Collision.check_collision(snake, food, screen_width, screen_height)
    
    # Assert
    assert collision_result is False


def test_collision_detection_wall_collision():
    """Test collision detection when snake hits the wall."""
    # Arrange
    snake = Snake((-10, 100))  # Head positioned outside left boundary
    food = Food(40, 30, 20)
    screen_width = 800
    screen_height = 600
    
    # Act
    collision_result = Collision.check_collision(snake, food, screen_width, screen_height)
    
    # Assert
    assert collision_result is True


def test_collision_detection_self_collision():
    """Test collision detection when snake collides with itself."""
    # Arrange
    snake = Snake((100, 100))
    # Add a segment that will cause self-collision when moved
    snake._segments.append((100, 100))
    food = Food(40, 30, 20)
    screen_width = 800
    screen_height = 600
    
    # Act
    collision_result = Collision.check_collision(snake, food, screen_width, screen_height)
    
    # Assert
    assert collision_result is True


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Store original position
    original_position = food.position
    
    # Act
    food.generate_food()
    
    # Assert
    assert food.position != original_position
    assert 0 <= food.position[0] // segment_size < grid_width
    assert 0 <= food.position[1] // segment_size < grid_height


def test_snake_movement():
    """Test that snake moves in the correct direction."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store original head position
    original_head = snake.head
    
    # Act
    snake.move()
    
    # Assert
    expected_new_head = (original_head[0] + snake.segment_size, original_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that snake grows when instructed to."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    initial_length = len(snake.segments)
    
    # Act
    snake.grow()
    
    # Assert
    assert len(snake.segments) == initial_length + 1
    assert snake.segments[-1] == initial_position  # New segment at tail position


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    # Arrange
    snake = Snake((100, 100))
    
    # Store original direction
    original_direction = snake._direction
    
    # Act
    snake.change_direction((0, -1))  # Change to up
    
    # Assert
    assert snake._direction == (0, -1)
    
    # Try to change to opposite direction (should not work)
    snake.change_direction((0, 1))  # Try to go down
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_food_collision_check():
    """Test food collision detection."""
    # Arrange
    snake = Snake((100, 100))
    food = Food(40, 30, 20)
    # Position food at snake's head
    food.position = (100, 100)
    food.rect.x = 100
    food.rect.y = 100
    
    # Act
    collision_result = Collision.check_food_collision(snake, food)
    
    # Assert
    assert collision_result is True


def test_game_run_method():
    """Test that the game run method returns appropriate values."""
    # Arrange
    game = Game(800, 600, 20, 10)
    
    # Act & Assert - Just verify it doesn't crash
    # Note: This test won't actually run the full game loop due to pygame requirements
    # But we can at least verify the method exists and is callable
    assert hasattr(game, 'run_game')
    assert callable(getattr(game, 'run_game'))