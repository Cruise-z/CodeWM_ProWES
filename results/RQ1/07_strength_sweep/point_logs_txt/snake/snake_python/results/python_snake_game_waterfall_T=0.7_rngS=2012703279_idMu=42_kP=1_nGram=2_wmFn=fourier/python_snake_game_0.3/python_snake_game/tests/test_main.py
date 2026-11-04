"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between game components and validates
that the fundamental game mechanics operate as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    segment_size = 20
    initial_position = (100, 100)
    
    # Act
    game = Game(screen_width, screen_height, segment_size, initial_position)
    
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
    """Test that the snake moves correctly in different directions."""
    # Arrange
    initial_position = (100, 100)
    segment_size = 20
    snake = Snake(initial_position, segment_size)
    
    # Act & Assert - Move right
    original_head = snake.head
    snake.move()
    assert snake.head[0] == original_head[0] + segment_size
    assert snake.head[1] == original_head[1]
    
    # Act & Assert - Change direction up
    snake.change_direction((0, -1))
    original_head = snake.head
    snake.move()
    assert snake.head[0] == original_head[0]
    assert snake.head[1] == original_head[1] - segment_size


def test_food_generation():
    """Test that food is generated at valid positions."""
    # Arrange
    grid_width = 40
    grid_height = 30
    segment_size = 20
    food = Food(grid_width, grid_height, segment_size)
    
    # Act
    initial_position = food.position
    food._generate_food()
    
    # Assert
    assert 0 <= food.position[0] // segment_size < grid_width
    assert 0 <= food.position[1] // segment_size < grid_height
    assert food.position[0] % segment_size == 0
    assert food.position[1] % segment_size == 0


def test_collision_detection():
    """Test collision detection between snake and food."""
    # Arrange
    segment_size = 20
    snake_head = (100, 100)
    food_position = (100, 100)
    
    # Act
    collision_result = Collision.check_collision(
        snake_head, food_position, segment_size
    )
    
    # Assert
    assert collision_result is True
    
    # Arrange - Different positions
    snake_head = (100, 100)
    food_position = (120, 100)
    
    # Act
    collision_result = Collision.check_collision(
        snake_head, food_position, segment_size
    )
    
    # Assert
    assert collision_result is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    segment_size = 20
    screen_width = 800
    screen_height = 600
    
    # Act & Assert - Inside boundary
    snake_head = (100, 100)
    collision_result = Collision.check_boundary_collision(
        snake_head, screen_width, screen_height, segment_size
    )
    assert collision_result is False
    
    # Act & Assert - Outside left boundary
    snake_head = (-10, 100)
    collision_result = Collision.check_boundary_collision(
        snake_head, screen_width, screen_height, segment_size
    )
    assert collision_result is True
    
    # Act & Assert - Outside top boundary
    snake_head = (100, -10)
    collision_result = Collision.check_boundary_collision(
        snake_head, screen_width, screen_height, segment_size
    )
    assert collision_result is True
    
    # Act & Assert - Outside right boundary
    snake_head = (810, 100)
    collision_result = Collision.check_boundary_collision(
        snake_head, screen_width, screen_height, segment_size
    )
    assert collision_result is True
    
    # Act & Assert - Outside bottom boundary
    snake_head = (100, 610)
    collision_result = Collision.check_boundary_collision(
        snake_head, screen_width, screen_height, segment_size
    )
    assert collision_result is True


def test_self_collision():
    """Test self-collision detection."""
    # Arrange
    segment_size = 20
    segments = [(100, 100), (80, 100), (60, 100)]
    
    # Act & Assert - No collision
    collision_result = Collision.check_self_collision(segments, segment_size)
    assert collision_result is False
    
    # Arrange - Self collision at head
    segments = [(100, 100), (80, 100), (100, 100)]
    
    # Act & Assert - Collision detected
    collision_result = Collision.check_self_collision(segments, segment_size)
    assert collision_result is True


def test_game_integration():
    """Test the integration of game components."""
    # Arrange
    game = Game(800, 600, 20, (100, 100))
    
    # Act - Simulate one game tick
    game.handle_input()  # No input, just process events
    game.update()  # Update game state
    
    # Assert - Snake moved, no game over yet
    assert game.snake.head[0] == 120  # Moved right
    assert game.game_over is False
    
    # Act - Simulate eating food
    # Manually set food position to match snake head
    game.food.position = game.snake.head
    game.update()  # Update game state again
    
    # Assert - Snake grew, score increased, new food generated
    assert len(game.snake.segments) == 2  # Snake grew
    assert game.score == 10  # Score increased
    # Note: We don't assert exact food position since it's randomly generated
    # But we can check it's not overlapping with snake
    assert game.food.position not in game.snake.segments


def test_game_run_returns_string():
    """Test that run_game returns a string."""
    # Arrange
    game = Game(800, 600, 20, (100, 100))
    
    # Act
    result = game.run_game()
    
    # Assert
    assert isinstance(result, str)
    # Since we're not actually running the full game loop here,
    # we expect it to return "quit" because no game over condition was met
    assert result in ["game_over", "quit"]