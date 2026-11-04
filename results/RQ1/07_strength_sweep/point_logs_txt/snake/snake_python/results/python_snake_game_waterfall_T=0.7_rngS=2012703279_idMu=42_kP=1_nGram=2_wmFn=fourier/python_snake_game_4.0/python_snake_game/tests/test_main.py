"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
by testing the fundamental game components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from pygame import Vector2

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Arrange
    grid_size = (20, 20)
    initial_snake_pos = (10, 10)
    initial_direction = (1, 0)
    window_size = (600, 600)
    
    # Act
    game = Game(
        grid_size=grid_size,
        initial_snake_position=initial_snake_pos,
        initial_direction=initial_direction,
        window_size=window_size
    )
    
    # Assert
    assert game.score == 0
    assert game.game_over is False
    assert game._grid_size == grid_size
    assert game._window_size == window_size
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Arrange
    initial_pos = (5, 5)
    initial_dir = (1, 0)  # Moving right
    snake = Snake(initial_position=initial_pos, initial_direction=initial_dir)
    
    # Act
    snake.move()
    
    # Assert
    expected_head = Vector2(6, 5)  # Should have moved right
    assert snake.head == expected_head
    assert len(snake.segments) == 1  # No growth yet


def test_snake_growth():
    """Test that snake grows when instructed."""
    # Arrange
    initial_pos = (5, 5)
    initial_dir = (1, 0)
    snake = Snake(initial_position=initial_pos, initial_direction=initial_dir)
    
    # Act
    snake.grow()
    snake.move()  # Move to apply growth
    
    # Assert
    assert len(snake.segments) == 2  # Should have grown
    assert snake.head == Vector2(6, 5)  # Head moved to new position


def test_food_generation():
    """Test that food generates correctly."""
    # Arrange
    grid_size = (10, 10)
    food = Food(grid_size=grid_size)
    
    # Act
    initial_pos = food.position
    
    # Assert
    assert isinstance(food.position, Vector2)
    assert 0 <= food.position.x < grid_size[0]
    assert 0 <= food.position.y < grid_size[1]


def test_collision_detection():
    """Test basic collision detection logic."""
    # Arrange
    grid_size = (20, 20)
    collision = Collision(grid_size=grid_size)
    
    # Create a snake at position (5, 5) facing right
    snake = Snake(initial_position=(5, 5), initial_direction=(1, 0))
    
    # Create food at the same position as snake head
    food = Food(grid_size=grid_size)
    food._position = Vector2(5, 5)  # Override to match snake head
    
    # Act & Assert
    # Check if snake collides with itself (should not initially)
    assert collision.check_collision(snake, food) is False
    
    # Check if snake eats food (should be true with same position)
    assert collision.check_food_collision(snake, food) is True
    
    # Check boundary collision (snake head at (5, 5) - within bounds)
    assert collision.check_boundary_collision(snake) is False
    
    # Check boundary collision with out-of-bounds snake
    snake_outside = Snake(initial_position=(-1, 5), initial_direction=(1, 0))
    assert collision.check_boundary_collision(snake_outside) is True


def test_game_over_conditions():
    """Test that game ends correctly under collision conditions."""
    # Arrange
    game = Game()
    
    # Mock the collision checker to immediately trigger game over
    with patch.object(game._collision, 'check_collision', return_value=True):
        # Act
        game._update_game_state()
        
        # Assert
        assert game.game_over is True
        assert game.score == 0  # Score unchanged due to immediate game over


def test_food_generation_not_on_snake():
    """Test that food never generates on top of snake segments."""
    # Arrange
    grid_size = (10, 10)
    snake = Snake(initial_position=(5, 5), initial_direction=(1, 0))
    food = Food(grid_size=grid_size)
    
    # Make snake grow to have two segments
    snake.grow()
    snake.move()
    
    # Act
    # Generate food, ensuring it won't overlap with snake
    food.generate_food(snake.segments)
    
    # Assert
    # Food should not be on snake head
    assert food.position != snake.head
    # Food should not be on snake body
    assert food.position not in snake.segments[1:]


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    # Arrange
    initial_pos = (5, 5)
    initial_dir = (1, 0)  # Right
    snake = Snake(initial_position=initial_pos, initial_direction=initial_dir)
    
    # Act
    # Try changing to up
    snake.change_direction((0, -1))
    
    # Assert
    assert snake.direction == Vector2(0, -1)  # Should be up now
    
    # Act
    # Try changing to down (valid direction)
    snake.change_direction((0, 1))
    
    # Assert
    assert snake.direction == Vector2(0, 1)  # Should be down now
    
    # Act
    # Try changing to left (opposite of current) - should not change
    snake.change_direction((-1, 0))
    
    # Assert
    # Direction should remain down as we're trying to reverse into ourselves
    assert snake.direction == Vector2(0, 1)  # Still down


def test_snake_self_collision():
    """Test that snake detects self collision properly."""
    # Arrange
    snake = Snake(initial_position=(5, 5), initial_direction=(1, 0))
    
    # Make snake grow and move so head ends up on body
    snake.grow()  # Now has 2 segments
    snake.move()  # Moves head to (6, 5)
    snake.change_direction((0, 1))  # Turn down
    snake.move()  # Moves head to (6, 6)
    snake.change_direction((-1, 0))  # Turn left
    snake.move()  # Moves head to (5, 6) - back onto first body segment
    
    # Act
    collides = snake.collides_with_self()
    
    # Assert
    assert collides is True