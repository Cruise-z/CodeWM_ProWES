"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule
are functioning correctly according to the project protocol.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object can be initialized properly."""
    # Arrange
    screen_width = 800
    screen_height = 600
    grid_width = 20
    grid_height = 15
    segment_size = 20
    fps = 10
    
    # Act
    game = Game(
        screen_width=screen_width,
        screen_height=screen_height,
        grid_width=grid_width,
        grid_height=grid_height,
        segment_size=segment_size,
        fps=fps
    )
    
    # Assert
    assert game.screen_width == screen_width
    assert game.screen_height == screen_height
    assert game.grid_width == grid_width
    assert game.grid_height == grid_height
    assert game.segment_size == segment_size
    assert game.fps == fps
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)


def test_snake_movement():
    """Test that the Snake can move in different directions."""
    # Arrange
    initial_position = (100, 100)
    initial_direction = (1, 0)  # Moving right
    segment_size = 20
    
    snake = Snake(
        initial_position=initial_position,
        initial_direction=initial_direction,
        segment_size=segment_size
    )
    
    # Act
    snake.move()
    
    # Assert
    segments = snake.get_all_segments()
    assert len(segments) == 1
    assert segments[0] == (120, 100)  # Should have moved 20 pixels to the right


def test_food_generation():
    """Test that Food can generate a new position."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    
    food = Food(
        grid_width=grid_width,
        grid_height=grid_height,
        segment_size=segment_size
    )
    
    # Act
    old_position = food.get_position()
    food.generate_food()
    new_position = food.get_position()
    
    # Assert
    assert old_position != new_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    assert isinstance(new_position[0], int)
    assert isinstance(new_position[1], int)


def test_collision_detection():
    """Test that Collision can detect collisions between snake and food."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    
    snake = Snake(
        initial_position=(100, 100),
        initial_direction=(1, 0),
        segment_size=segment_size
    )
    
    food = Food(
        grid_width=grid_width,
        grid_height=grid_height,
        segment_size=segment_size
    )
    
    # Set food position to match snake head position
    food.position = (100, 100)
    
    collision = Collision(
        grid_width=grid_width,
        grid_height=grid_height,
        segment_size=segment_size
    )
    
    # Act
    result = collision.check_collision(snake, food)
    
    # Assert
    assert result is True


def test_boundary_collision():
    """Test that Collision detects when snake hits boundary."""
    # Arrange
    grid_width = 20
    grid_height = 15
    segment_size = 20
    
    # Create a snake positioned at the boundary
    snake = Snake(
        initial_position=(-20, 100),  # Off the left edge
        initial_direction=(1, 0),
        segment_size=segment_size
    )
    
    collision = Collision(
        grid_width=grid_width,
        grid_height=grid_height,
        segment_size=segment_size
    )
    
    # Act
    result = collision.check_boundary_collision(snake)
    
    # Assert
    assert result is True


def test_self_collision():
    """Test that Collision detects when snake collides with itself."""
    # Arrange
    segment_size = 20
    
    # Create a snake with overlapping segments
    snake = Snake(
        initial_position=(100, 100),
        initial_direction=(1, 0),
        segment_size=segment_size
    )
    
    # Manually add a segment that will cause self collision
    snake.segments.append((100, 100))  # Duplicate head position
    
    collision = Collision(
        grid_width=20,
        grid_height=15,
        segment_size=segment_size
    )
    
    # Act
    result = collision.check_self_collision(snake)
    
    # Assert
    assert result is True


def test_runtime_wiring():
    """Test that the main runtime components can be imported and used together."""
    # Arrange & Act & Assert
    # These imports should work without errors
    from python_snake_game import Game, Snake, Food, Collision
    
    # Create instances to verify they work together
    game = Game()
    snake = Snake()
    food = Food()
    collision = Collision()
    
    # Verify they're the correct types
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    assert isinstance(collision, Collision)