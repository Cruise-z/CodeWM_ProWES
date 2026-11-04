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
    assert game.running is False
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert - Move right
    original_head = snake.get_head_position()
    snake.change_direction((segment_size, 0))
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size, original_head[1])
    
    # Act & Assert - Move down
    snake.change_direction((0, segment_size))
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size, original_head[1] + segment_size)
    
    # Act & Assert - Move left
    snake.change_direction((-segment_size, 0))
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size - segment_size, original_head[1] + segment_size)
    
    # Act & Assert - Move up
    snake.change_direction((0, -segment_size))
    snake.move()
    new_head = snake.get_head_position()
    assert new_head == (original_head[0] + segment_size - segment_size, original_head[1] + segment_size - segment_size)


def test_food_generation():
    """Test that Food can be generated at random positions."""
    # Arrange
    grid_width = 20
    grid_height = 20
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # The position should have changed
    assert old_position != new_position
    # Position should be within the grid bounds
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Arrange
    segment_size = 20
    snake = Snake((0, 0), segment_size)
    food = Food(20, 20, segment_size)
    
    # Place food at snake's head position
    food.position = (0, 0)
    
    # Create collision detector
    collision = Collision(800, 600, segment_size)
    
    # Act
    result = collision.check_snake_food_collision(snake, food)
    
    # Assert
    assert result is True


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    # Arrange
    segment_size = 20
    snake = Snake((0, 0), segment_size)
    collision = Collision(800, 600, segment_size)
    
    # Act & Assert - Boundary collision
    # Move snake outside boundary
    snake.change_direction((-segment_size, 0))  # Move left
    snake.move()
    result = collision.check_snake_boundary_collision(snake)
    assert result is True
    
    # Act & Assert - Self collision (create a simple self collision scenario)
    # Reset snake to center
    snake = Snake((100, 100), segment_size)
    # Make snake move to create self collision
    snake.change_direction((segment_size, 0))  # Right
    snake.move()
    snake.change_direction((0, segment_size))  # Down
    snake.move()
    snake.change_direction((-segment_size, 0))  # Left
    snake.move()
    # Now snake head is at (100, 100) and body is at (80, 100), (80, 120), (100, 120)
    # If we move up, head goes to (100, 80) then right, head goes to (120, 80) then down
    # We'll simplify this by directly manipulating the segments to cause self collision
    snake.segments = [(100, 100), (80, 100), (80, 120), (100, 120), (100, 100)]
    result = collision.check_snake_self_collision(snake)
    assert result is True