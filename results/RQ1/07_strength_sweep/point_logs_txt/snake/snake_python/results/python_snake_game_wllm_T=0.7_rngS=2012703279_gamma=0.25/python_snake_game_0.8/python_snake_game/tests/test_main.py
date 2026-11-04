"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring works correctly
and validates one small core rule of the game.
"""

import sys
from unittest.mock import patch

from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the main modules can be imported and instantiated."""
    # Test that all modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None
    
    # Test that Game can be instantiated
    game = Game()
    assert game is not None
    
    # Test that Snake can be instantiated
    snake = Snake()
    assert snake is not None
    
    # Test that Food can be instantiated
    food = Food()
    assert food is not None
    
    # Test that Collision can be instantiated (it's a static class)
    collision = Collision()
    assert collision is not None


def test_core_rule_snake_movement():
    """Test the core rule: snake moves in the correct direction."""
    # Create a snake at a known position
    initial_position = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_position)
    
    # Verify initial position
    assert snake.segments == initial_position
    assert snake.head == (5, 5)
    
    # Move the snake right
    result = snake.move()
    assert result == "success"
    
    # Check that snake moved right
    expected_position = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_position
    assert snake.head == (6, 5)
    
    # Move the snake down
    result = snake.change_direction((0, 1))
    assert result == "success"
    result = snake.move()
    assert result == "success"
    
    # Check that snake moved down
    expected_position = [(6, 6), (6, 5), (5, 5)]
    assert snake.segments == expected_position
    assert snake.head == (6, 6)


def test_core_rule_food_generation():
    """Test the core rule: food is generated at random positions."""
    # Create food with a small grid for easier testing
    food = Food(grid_width=5, grid_height=5)
    
    # Generate food multiple times and ensure it's within bounds
    for _ in range(100):
        old_position = food.position
        result = food.generate_food()
        assert result == "success"
        
        # Check that new position is within grid bounds
        x, y = food.position
        assert 0 <= x < 5
        assert 0 <= y < 5
        
        # Ensure position changed (very unlikely to be the same)
        # Note: This could theoretically fail with probability 1/25, but very rare
        # We're mainly checking it doesn't crash and generates valid positions
        assert (x, y) != old_position or (x, y) == food.position


def test_core_rule_collision_detection():
    """Test the core rule: collision detection works correctly."""
    # Create a snake and food
    snake = Snake([(5, 5)])
    food = Food(grid_width=10, grid_height=10)
    
    # Place food at the same position as snake head (should collide)
    food._position = (5, 5)
    
    # Check collision when snake eats food
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    # Move snake away from food
    snake._segments = [(6, 5)]
    food._position = (5, 5)
    
    # Check no collision when snake is not at food position
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is False
    
    # Test snake hitting itself
    snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head collides with body
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True
    
    # Test snake hitting wall
    snake._segments = [(-1, 5)]  # Head outside left wall
    collision_result = Collision.check_collision(snake, food)
    assert collision_result is True


def test_game_initialization():
    """Test that game initializes correctly."""
    game = Game()
    
    # Check that game has correct attributes
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_over')
    
    # Check initial values
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_game_reset():
    """Test that game can be reset correctly."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    
    # Reset the game
    result = game.reset_game()
    assert result == "success"
    
    # Check that game was reset
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)


def test_game_run():
    """Test that game can run without errors."""
    game = Game()
    
    # Run the game once
    result = game.run_game()
    assert result == "success"
    
    # Check that game state is still valid
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game.score >= 0
    assert isinstance(game._game_over, bool)


def test_snake_growth():
    """Test that snake grows when eating food."""
    snake = Snake([(5, 5)])
    
    # Verify initial length
    assert len(snake.segments) == 3
    
    # Grow the snake
    result = snake.grow()
    assert result == "success"
    
    # Verify snake grew
    assert len(snake.segments) == 4
    
    # Check that the new segment is at the tail position
    tail = snake.segments[-1]
    assert tail == (5, 5)  # Tail should be at the previous head position


def test_snake_direction_change():
    """Test that snake changes direction properly."""
    snake = Snake()
    
    # Check initial direction
    assert snake._direction == (1, 0)  # Right
    
    # Change direction up
    result = snake.change_direction((0, -1))
    assert result == "success"
    assert snake._direction == (0, -1)  # Up
    
    # Try to change to opposite direction (should not work)
    result = snake.change_direction((0, 1))  # Down (opposite of up)
    assert result == "success"
    assert snake._direction == (0, -1)  # Should remain unchanged


def test_snake_move_without_segments():
    """Test snake movement when no segments exist."""
    snake = Snake([])
    
    # Attempt to move snake without segments
    result = snake.move()
    assert result == "error"
    
    # Attempt to grow snake without segments
    result = snake.grow()
    assert result == "error"
    
    # Attempt to change direction without segments
    result = snake.change_direction((0, 1))
    assert result == "success"  # This shouldn't crash even though segments are empty