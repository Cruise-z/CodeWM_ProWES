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
    assert old_position != new_position
    # Check that position is within grid bounds
    assert 0 <= new_position[0] // segment_size < grid_width
    assert 0 <= new_position[1] // segment_size < grid_height


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    collision = Collision(screen_width, screen_height, segment_size)
    
    # Act & Assert - Boundary collision
    snake_outside = Snake((screen_width, screen_height), segment_size)
    assert collision.check_snake_boundary_collision(snake_outside) is True
    
    # Act & Assert - No boundary collision
    snake_inside = Snake((screen_width//2, screen_height//2), segment_size)
    assert collision.check_snake_boundary_collision(snake_inside) is False
    
    # Act & Assert - Self collision (simple case)
    snake_self_collision = Snake((100, 100), segment_size)
    # Manually create a self collision by making head equal to body segment
    snake_self_collision.segments = [(100, 100), (100, 100)]
    assert collision.check_snake_self_collision(snake_self_collision) is True
    
    # Act & Assert - No self collision
    snake_no_self_collision = Snake((100, 100), segment_size)
    snake_no_self_collision.segments = [(100, 100), (120, 100)]
    assert collision.check_snake_self_collision(snake_no_self_collision) is False


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    # Arrange
    game = Game()
    
    # Act & Assert - Boundary collision triggers game over
    game.snake = Snake((game.screen_width, game.screen_height), game.segment_size)
    game.update()
    assert game.game_over is True
    
    # Act & Assert - Restart game resets state
    game.restart_game()
    assert game.game_over is False
    assert game.score == 0
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)