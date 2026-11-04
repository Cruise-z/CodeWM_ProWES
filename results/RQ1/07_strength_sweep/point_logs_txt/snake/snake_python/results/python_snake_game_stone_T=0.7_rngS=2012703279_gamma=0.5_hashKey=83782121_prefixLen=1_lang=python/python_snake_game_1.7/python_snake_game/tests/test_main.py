"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
as specified in the task requirements.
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
    grid_size = 20
    initial_speed = 10
    
    # Act
    game = Game(
        screen_width=screen_width,
        screen_height=screen_height,
        grid_size=grid_size,
        initial_speed=initial_speed
    )
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_size == grid_size
    assert game.initial_speed == initial_speed
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    assert game.score == 0
    assert game.game_over is False
    assert game.speed == initial_speed


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Act
    initial_head = snake.head
    snake.move()
    new_head = snake.head
    
    # Assert
    assert initial_head == (100, 100)
    assert new_head == (120, 100)  # Moving right by segment_size


def test_food_generation():
    """Test that food can be generated at random positions."""
    # Arrange
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Act
    initial_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert isinstance(initial_position, tuple)
    assert isinstance(new_position, tuple)
    assert len(initial_position) == 2
    assert len(new_position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Arrange
    collision = Collision(grid_size=20, screen_width=800, screen_height=600)
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    food_position = (100, 100)
    
    # Act
    collision_result = collision.check_collision(snake_segments, food_position)
    
    # Assert
    assert collision_result is True


def test_boundary_collision():
    """Test boundary collision detection."""
    # Arrange
    collision = Collision(grid_size=20, screen_width=800, screen_height=600)
    snake_segments = [(-20, 100)]  # Head outside left boundary
    
    # Act
    collision_result = collision.check_boundary_collision(snake_segments)
    
    # Assert
    assert collision_result is True


def test_self_collision():
    """Test self collision detection."""
    # Arrange
    collision = Collision(grid_size=20, screen_width=800, screen_height=600)
    snake_segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    
    # Act
    collision_result = collision.check_self_collision(snake_segments)
    
    # Assert
    assert collision_result is True


def test_game_over_condition():
    """Test that game over is properly detected."""
    # Arrange
    collision = Collision(grid_size=20, screen_width=800, screen_height=600)
    snake_segments = [(800, 100)]  # Head outside right boundary
    food_position = (100, 100)
    
    # Act
    game_over = collision.check_game_over(snake_segments, food_position)
    
    # Assert
    assert game_over is True


def test_runtime_wiring():
    """Test that all components can be imported and instantiated together."""
    # Arrange & Act & Assert
    # These imports and instantiations should not raise exceptions
    try:
        game = Game()
        snake = Snake()
        food = Food()
        collision = Collision()
        
        # Verify they're the correct types
        assert isinstance(game, Game)
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
    except Exception as e:
        pytest.fail(f"Runtime wiring test failed with exception: {e}")