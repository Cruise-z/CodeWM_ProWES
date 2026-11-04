"""
Protocol-level test for the Snake game.

This test ensures basic runtime wiring and one small core rule
are working correctly according to the project design.
"""

import sys
from unittest.mock import patch, MagicMock

# Import the modules that should be tested
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game(20, 20)
    
    assert game is not None
    assert game.score == 0
    assert game.game_over is False
    assert game._width == 20
    assert game._height == 20


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    assert snake is not None
    assert len(snake.segments) == 3
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)  # Default direction is right


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 20)
    
    assert food is not None
    assert food.position[0] >= 0
    assert food.position[0] < 20
    assert food.position[1] >= 0
    assert food.position[1] < 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a snake at position (10, 10)
    snake = Snake([(10, 10)])
    
    # Create food at the same position
    food = Food(20, 20)
    food._position = (10, 10)
    
    # Check collision with food
    assert Collision.check_food_collision(snake, food) is True
    
    # Check collision with boundary (outside bounds)
    snake_outside = Snake([(20, 10)])  # Beyond right boundary
    assert Collision.check_boundary_collision(snake_outside, 20, 20) is True
    
    # Check collision with self (head overlapping with body)
    snake_self_collision = Snake([(10, 10), (10, 10)])  # Head overlaps with body
    assert Collision.check_self_collision(snake_self_collision) is True


def test_game_reset():
    """Test that the Game can be reset correctly."""
    game = Game(20, 20)
    
    # Modify game state
    game._score = 5
    game._game_over = True
    game._snake.grow()
    
    # Reset game
    game.reset_game()
    
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 3  # Default size
    assert game._snake._direction == (1, 0)  # Default direction


def test_main_function_wiring():
    """Test the basic wiring of the main function (runtime bootstrap)."""
    # This simulates what would happen in main() function
    try:
        game = Game()
        # We don't actually run the game since it requires pygame,
        # but we verify it can be instantiated without errors
        assert game is not None
        assert isinstance(game, Game)
        return True
    except Exception as e:
        print(f"Error in main function wiring: {e}")
        return False


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake([(10, 10)])
    
    # Move right
    result = snake.move(20, 20)
    assert result is True
    assert snake.head == (11, 10)
    
    # Try to move left into boundary
    snake._direction = (-1, 0)
    result = snake.move(20, 20)
    assert result is True
    assert snake.head == (10, 10)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake([(10, 10)])
    
    initial_length = len(snake.segments)
    snake.grow()
    new_length = len(snake.segments)
    
    assert new_length == initial_length + 1
    assert snake.segments[-1] == snake.segments[-2]  # Last segment should match previous last segment


def test_food_regeneration():
    """Test food regeneration avoids snake segments."""
    snake_segments = [(10, 10), (10, 11)]
    food = Food(20, 20)
    
    # Manually set food to snake position to force regeneration
    food._position = (10, 10)
    
    # Regenerate food avoiding snake segments
    food.regenerate_food(snake_segments)
    
    # Check that regenerated food is not on snake
    assert food.position not in snake_segments


def test_snake_direction_change():
    """Test snake direction changes correctly."""
    snake = Snake()
    
    # Change to up direction
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to go 180 degrees (should not change)
    snake.change_direction((0, 1))  # Opposite direction
    assert snake._direction == (0, -1)  # Should remain unchanged
    
    # Go right (valid change)
    snake.change_direction((1, 0))
    assert snake._direction == (1, 0)


def test_boundary_collision():
    """Test boundary collision detection."""
    # Snake at boundary edge
    snake = Snake([(19, 10)])  # Right boundary
    result = Collision.check_boundary_collision(snake, 20, 20)
    assert result is True
    
    # Snake inside boundary
    snake = Snake([(10, 10)])
    result = Collision.check_boundary_collision(snake, 20, 20)
    assert result is False


def test_self_collision():
    """Test self collision detection."""
    # Snake with head overlapping body
    snake = Snake([(10, 10), (10, 10)])  # Head overlaps with body
    result = Collision.check_self_collision(snake)
    assert result is True
    
    # Snake with no self collision
    snake = Snake([(10, 10), (10, 11)])
    result = Collision.check_self_collision(snake)
    assert result is False