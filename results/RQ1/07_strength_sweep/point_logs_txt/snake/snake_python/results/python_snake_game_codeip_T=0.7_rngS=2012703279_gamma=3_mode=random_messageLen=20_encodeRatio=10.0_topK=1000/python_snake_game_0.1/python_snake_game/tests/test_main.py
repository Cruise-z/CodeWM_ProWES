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
    assert game.score == 0
    assert not game.game_over


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act & Assert
    # Test initial state
    assert snake.get_head_position() == initial_position
    assert snake.direction == (1, 0)  # Should start moving right
    
    # Test moving up
    snake.change_direction((0, -1))
    snake.move()
    expected_position = (100, 80)  # Moving up 20 pixels
    assert snake.get_head_position() == expected_position
    
    # Test moving left
    snake.change_direction((-1, 0))
    snake.move()
    expected_position = (80, 80)  # Moving left 20 pixels
    assert snake.get_head_position() == expected_position
    
    # Test moving down
    snake.change_direction((0, 1))
    snake.move()
    expected_position = (80, 100)  # Moving down 20 pixels
    assert snake.get_head_position() == expected_position


def test_food_generation():
    """Test that Food can generate food at random positions."""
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
    # Position should have changed
    assert new_position != original_position
    
    # Position should be within grid bounds
    x, y = new_position
    assert 0 <= x < grid_width * segment_size
    assert 0 <= y < grid_height * segment_size


def test_collision_detection():
    """Test collision detection logic."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Test wall collision
    # Inside bounds - should not collide
    assert not collision.check_wall_collision((100, 100))
    
    # Outside bounds - should collide
    assert collision.check_wall_collision((-10, 100))  # Left wall
    assert collision.check_wall_collision((810, 100))  # Right wall
    assert collision.check_wall_collision((100, -10))  # Top wall
    assert collision.check_wall_collision((100, 610))  # Bottom wall
    
    # Test self collision
    # Create a snake with overlapping segments
    segments = [(100, 100), (120, 100), (100, 100)]  # Head overlaps with body
    assert collision.check_self_collision(segments)
    
    # Create a snake without overlapping segments
    segments = [(100, 100), (120, 100), (140, 100)]
    assert not collision.check_self_collision(segments)


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    # Arrange
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Act
    initial_segments = snake.get_all_segments()
    snake.grow()
    after_grow_segments = snake.get_all_segments()
    
    # Assert
    assert len(after_grow_segments) == len(initial_segments) + 1
    # The new segment should be at the same position as the tail
    assert after_grow_segments[-1] == initial_segments[-1]


def test_food_consumption():
    """Test that food consumption works correctly."""
    # Arrange
    game = Game(800, 600, 20)
    
    # Set up a scenario where snake head is at food position
    # Move snake to food position
    snake_head = game.food.get_position()
    game.snake.segments = [snake_head]  # Place snake head at food position
    
    # Act
    initial_score = game.score
    initial_segments = len(game.snake.get_all_segments())
    
    # Manually trigger collision check (simulating game update)
    snake_segments = game.snake.get_all_segments()
    food_position = game.food.get_position()
    
    if game.collision.check_collision(snake_segments, food_position):
        game.snake.grow()
        game.food.generate_food()
        game.score += 10
    
    # Assert
    assert game.score == initial_score + 10
    assert len(game.snake.get_all_segments()) == initial_segments + 1