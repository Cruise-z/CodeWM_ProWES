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
    assert game.grid_width == screen_width // segment_size
    assert game.grid_height == screen_height // segment_size
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test that the snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert - Test initial direction is right
    assert snake.direction == (1, 0)
    
    # Act - Move snake
    snake.move()
    
    # Assert - Snake moved one segment to the right
    expected_position = (100 + segment_size, 100)
    assert snake.get_head_position() == expected_position
    
    # Act - Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    
    # Assert - Snake moved up
    expected_position = (100 + segment_size, 100 - segment_size)
    assert snake.get_head_position() == expected_position


def test_food_generation():
    """Test that food can be generated at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    # Position should be within grid boundaries
    assert 0 <= new_position[0] // segment_size < grid_width
    assert 0 <= new_position[1] // segment_size < grid_height
    # Position should be in pixel coordinates
    assert new_position[0] % segment_size == 0
    assert new_position[1] % segment_size == 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert - Wall collision at boundary
    assert collision.check_wall_collision((0, 0)) is False
    assert collision.check_wall_collision((-1, 0)) is True
    assert collision.check_wall_collision((screen_width, 0)) is True
    assert collision.check_wall_collision((0, screen_height)) is True
    
    # Act & Assert - Food collision
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(snake_head, food_position) is True
    
    food_position = (120, 100)
    assert collision.check_food_collision(snake_head, food_position) is False
    
    # Act & Assert - Self collision
    body_positions = [(90, 100), (80, 100)]
    assert collision.check_self_collision(snake_head, body_positions) is False
    
    body_positions = [(100, 100), (80, 100)]
    assert collision.check_self_collision(snake_head, body_positions) is True


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Arrange
    game = Game()
    
    # Act & Assert - Initial state
    assert game.game_over is False
    
    # Act - Simulate wall collision
    # We'll directly set up a scenario where snake hits wall
    game.snake = Snake((0, 0), 20)
    game.snake.change_direction((-1, 0))  # Move left to hit wall
    game.snake.move()
    
    # Update game state to trigger collision check
    game.update()
    
    # Assert - Game should be over due to wall collision
    assert game.game_over is True


def test_score_increases():
    """Test that score increases when food is eaten."""
    # Arrange
    game = Game()
    
    # Act - Manually trigger food collision
    # Set snake head to food position
    food_position = game.food.get_position()
    game.snake = Snake(food_position, 20)
    
    # Update to trigger food collision
    game.update()
    
    # Assert - Score should increase
    assert game.score == 10