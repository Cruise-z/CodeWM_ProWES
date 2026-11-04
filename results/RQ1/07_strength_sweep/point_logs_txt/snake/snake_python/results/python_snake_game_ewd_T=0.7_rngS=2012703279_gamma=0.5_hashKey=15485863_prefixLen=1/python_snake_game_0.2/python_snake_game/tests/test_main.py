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
    
    # Act & Assert - Test initial state
    assert snake.get_head_position() == initial_position
    assert snake.direction == (1, 0)  # Should start moving right
    
    # Act - Move snake
    snake.move()
    
    # Assert - Check movement
    expected_position = (120, 100)  # Moving right by segment size (20)
    assert snake.get_head_position() == expected_position


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    grid_width = 40  # 800 / 20
    grid_height = 30  # 600 / 20
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # Position should be within grid bounds
    assert 0 <= initial_position[0] < grid_width * segment_size
    assert 0 <= initial_position[1] < grid_height * segment_size
    assert 0 <= new_position[0] < grid_width * segment_size
    assert 0 <= new_position[1] < grid_height * segment_size


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Arrange
    segment_size = 20
    collision = Collision(800, 600, segment_size)
    
    # Act & Assert - Test collision when positions match
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_collision(snake_head, food_position) is True
    
    # Act & Assert - Test collision when positions don't match
    snake_head = (100, 100)
    food_position = (120, 100)
    assert collision.check_collision(snake_head, food_position) is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    segment_size = 20
    collision = Collision(800, 600, segment_size)
    
    # Act & Assert - Test collision when snake head is outside boundaries
    head_position = (-10, 100)
    assert collision.check_boundary_collision(head_position) is True
    
    head_position = (810, 100)
    assert collision.check_boundary_collision(head_position) is True
    
    head_position = (100, -10)
    assert collision.check_boundary_collision(head_position) is True
    
    head_position = (100, 610)
    assert collision.check_boundary_collision(head_position) is True
    
    # Act & Assert - Test no collision when snake head is inside boundaries
    head_position = (100, 100)
    assert collision.check_boundary_collision(head_position) is False


def test_snake_growth():
    """Test that the snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act - Grow the snake
    snake.grow()
    
    # Assert - Check that snake has grown
    assert len(snake.segments) == 2  # Original head + new segment
    assert snake.segments[-1] == initial_position  # New segment at tail position


def test_snake_direction_change():
    """Test that the snake can change direction."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act - Change direction to up
    snake.change_direction((0, -1))
    
    # Assert - Check direction changed
    assert snake.direction == (0, -1)
    
    # Act - Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    
    # Assert - Direction should remain unchanged
    assert snake.direction == (0, -1)
    
    # Act - Change to left direction
    snake.change_direction((-1, 0))
    
    # Assert - Direction should now be left
    assert snake.direction == (-1, 0)


def test_game_run():
    """Test that the game can be run without errors (basic functionality)."""
    # Arrange
    game = Game()
    
    # Act & Assert - Just ensure the method exists and doesn't crash immediately
    # We're not actually running the full game loop here due to pygame requirements
    assert callable(game.run_game)
    
    # Test that we can access game components
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)