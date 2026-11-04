"""
Protocol-level test for the Snake Game.

This test ensures basic runtime wiring and validates one small core rule
as required by the project specification.
"""

import pytest
from unittest.mock import patch, MagicMock
from typing import Optional

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    grid_size = (20, 20)
    initial_pos = (10, 10)
    initial_dir = (1, 0)
    
    game = Game(grid_size, initial_pos, initial_dir)
    
    # Check that game components were initialized
    assert game.snake is not None
    assert game.food is not None
    assert game._collision is not None
    
    # Check that snake was initialized with correct values
    assert game.snake.head == (10, 10)
    assert game.snake.direction == (1, 0)
    
    # Check that food was initialized with correct grid size
    assert game.food._grid_size == grid_size
    
    # Check that collision was initialized with correct grid size
    assert game._collision._grid_size == grid_size


def test_game_update_moves_snake():
    """Test that game update moves the snake."""
    game = Game()
    
    # Store initial snake head position
    initial_head = game.snake.head.copy()
    
    # Update game state
    game.update()
    
    # Check that snake moved (head position changed)
    assert game.snake.head != initial_head


def test_game_update_grows_snake_when_eating_food():
    """Test that game update makes snake grow when it eats food."""
    game = Game()
    
    # Move snake to food position to trigger growth
    # First, get current food position
    food_pos = game.food.position
    
    # Move snake head to food position
    game._snake._segments[0] = food_pos
    
    # Store initial snake length
    initial_length = len(game.snake.segments)
    
    # Update game state (should trigger growth)
    game.update()
    
    # Check that snake grew (length increased)
    assert len(game.snake.segments) == initial_length + 1


def test_game_update_detects_self_collision():
    """Test that game update detects self collision."""
    # Create a snake that will collide with itself
    snake = Snake((10, 10), (1, 0))
    
    # Make the snake turn back on itself to cause collision
    # We'll manually manipulate segments to create a collision scenario
    snake._segments.append(snake.head + (0, 1))
    snake._segments.append(snake.head + (0, 2))
    snake._segments.append(snake.head + (0, 1))  # This will collide with previous segment
    
    # Now create a game with this snake
    game = Game()
    game._snake = snake
    
    # Store the original game over state
    original_game_over = game.game_over
    
    # Update game state
    game.update()
    
    # Check that game ended due to collision
    assert game.game_over == True


def test_collision_detection():
    """Test that collision detection works correctly."""
    grid_size = (20, 20)
    collision_detector = Collision(grid_size)
    
    # Test boundary collision
    snake_boundary = Snake((0, 10), (0, 0))  # Head at boundary
    food = Food(grid_size)
    
    assert collision_detector.check_boundary_collision(snake_boundary) == True
    
    # Test food collision
    snake_food = Snake((5, 5), (0, 0))
    food.position = (5, 5)  # Put food at same position as snake head
    
    assert collision_detector.check_food_collision(snake_food, food) == True
    
    # Test self collision (no self collision yet)
    snake_normal = Snake((5, 5), (1, 0))
    snake_normal.grow()  # Add a segment
    snake_normal.move()  # Move to make a collision condition
    
    # For now, let's just test that it returns boolean
    result = collision_detector.check_collision(snake_normal, food)
    assert isinstance(result, bool)


def test_food_generation():
    """Test that food generates correctly without overlapping snake."""
    grid_size = (20, 20)
    food = Food(grid_size)
    snake = Snake((5, 5), (1, 0))
    
    # Generate food
    food.generate_food(snake.segments)
    
    # Check that food position is valid (within grid)
    assert 0 <= food.position.x < grid_size[0]
    assert 0 <= food.position.y < grid_size[1]
    
    # Check that food is not at snake head
    assert food.position != snake.head
    
    # Check that food is not at any snake segment
    for segment in snake.segments:
        assert food.position != segment


def test_snake_movement():
    """Test that snake movement works as expected."""
    snake = Snake((10, 10), (1, 0))  # Start at (10,10), moving right
    
    # Store initial position
    initial_pos = snake.head.copy()
    
    # Move the snake
    snake.move()
    
    # Check that it moved correctly
    expected_pos = initial_pos + (1, 0)  # Should be (11, 10)
    assert snake.head == expected_pos


def test_snake_growth():
    """Test that snake grows when requested."""
    snake = Snake((10, 10), (1, 0))
    
    # Store initial length
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Move to apply growth
    snake.move()
    
    # Check that length increased
    assert len(snake.segments) == initial_length + 1


def test_snake_direction_change():
    """Test that snake changes direction correctly."""
    snake = Snake((10, 10), (1, 0))  # Moving right initially
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Check that direction changed
    assert snake.direction == (0, -1)
    
    # Try changing to opposite direction (should not change)
    snake.change_direction((0, 1))  # Going down
    
    # Direction should remain unchanged
    assert snake.direction == (0, -1)


def test_game_over_property():
    """Test that game over property works correctly."""
    game = Game()
    
    # Initially should not be game over
    assert game.game_over == False
    
    # Set game over manually
    game._game_over = True
    
    # Check that game over property reflects change
    assert game.game_over == True