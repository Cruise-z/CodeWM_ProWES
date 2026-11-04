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
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert not game.running
    assert game.score == 0
    assert not game.game_over


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    initial_position = (20, 20)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert - Test initial state
    assert snake.head == initial_position
    assert snake.length == 1
    
    # Act - Move right
    snake.change_direction((1, 0))
    snake.move()
    
    # Assert - Check new position
    expected_position = (40, 20)
    assert snake.head == expected_position
    assert snake.length == 2
    
    # Act - Move down
    snake.change_direction((0, 1))
    snake.move()
    
    # Assert - Check new position
    expected_position = (40, 40)
    assert snake.head == expected_position
    assert snake.length == 3


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    
    # Assert - Position should be within grid bounds
    pos_x, pos_y = initial_position
    assert 0 <= pos_x < grid_width * segment_size
    assert 0 <= pos_y < grid_height * segment_size
    assert pos_x % segment_size == 0
    assert pos_y % segment_size == 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    collision = Collision(grid_width, grid_height, segment_size)
    
    # Act & Assert - Wall collision test
    # Inside bounds - no collision
    assert not collision.check_wall_collision((100, 100))
    
    # Outside bounds - collision
    assert collision.check_wall_collision((-10, 100))
    assert collision.check_wall_collision((810, 100))
    assert collision.check_wall_collision((100, -10))
    assert collision.check_wall_collision((100, 610))
    
    # Act & Assert - Self collision test
    segments = [(100, 100), (80, 100), (60, 100)]
    head_position = (100, 100)
    
    # No collision with self
    assert not collision.check_self_collision(head_position, segments)
    
    # Collision with self
    segments_with_collision = [(100, 100), (80, 100), (100, 100)]
    assert collision.check_self_collision(head_position, segments_with_collision)
    
    # Act & Assert - Food collision test
    head_position = (100, 100)
    food_position = (100, 100)
    
    # Collision
    assert collision.check_food_collision(head_position, food_position)
    
    # No collision
    food_position = (120, 100)
    assert not collision.check_food_collision(head_position, food_position)


def test_game_integration():
    """Test integration of core game components."""
    # Arrange
    game = Game(400, 300, 20)
    
    # Act
    snake_segments = game.snake.get_segments()
    food_position = game.food.get_position()
    
    # Assert
    assert isinstance(snake_segments, list)
    assert len(snake_segments) > 0
    assert isinstance(food_position, tuple)
    assert len(food_position) == 2
    
    # Test that snake and food are positioned correctly
    assert game.snake.head == (20, 20)  # Default initial position
    assert game.snake.direction == (1, 0)  # Default direction is right


def test_direction_change_prevents_reverse():
    """Test that snake cannot reverse direction directly."""
    # Arrange
    snake = Snake((20, 20), 20)
    
    # Act
    initial_direction = snake.direction
    snake.change_direction((0, -1))  # Up
    after_up = snake.direction
    
    # Assert
    assert after_up == (0, -1)
    
    # Act - Try to reverse direction (should not change)
    snake.change_direction((0, 1))  # Down (reverse of up)
    after_down = snake.direction
    
    # Assert - Direction should remain unchanged
    assert after_down == (0, -1)
    
    # Act - Try valid direction change
    snake.change_direction((1, 0))  # Right
    after_right = snake.direction
    
    # Assert - Should have changed to right
    assert after_right == (1, 0)