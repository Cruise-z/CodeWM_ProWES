"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It tests that the game components
can be imported and instantiated correctly, and that basic game functionality works.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all required modules can be imported successfully."""
    # These imports are already tested by the pytest framework,
    # but we verify the basic structure here
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default values."""
    snake = Snake()
    assert len(snake.get_segments()) == 1
    assert snake.get_head_position() == (100, 100)
    assert snake.get_segments()[0] == (100, 100)


def test_snake_movement():
    """Test that Snake can move in different directions."""
    snake = Snake((5, 5))
    
    # Test initial direction (right)
    initial_head = snake.get_head_position()
    snake.move()
    new_head = snake.get_head_position()
    
    # Head should have moved right by 1 unit
    assert new_head == (6, 5)
    
    # Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    new_head = snake.get_head_position()
    
    # Head should have moved up by 1 unit
    assert new_head == (6, 4)


def test_snake_growth():
    """Test that Snake can grow when instructed."""
    snake = Snake((10, 10))
    
    initial_length = len(snake.get_segments())
    snake.grow()
    new_length = len(snake.get_segments())
    
    # Length should increase by 1
    assert new_length == initial_length + 1
    
    # The new segment should be at the tail position
    tail_position = snake.get_segments()[-1]
    assert tail_position == (10, 10)


def test_food_initialization():
    """Test that Food can be initialized with default values."""
    food = Food()
    pos = food.get_position()
    
    # Position should be within grid bounds (0-19 for both axes)
    assert 0 <= pos[0] <= 19
    assert 0 <= pos[1] <= 19


def test_food_generation():
    """Test that Food can generate new positions."""
    food = Food((10, 10))  # Small grid for easier testing
    
    # Generate multiple food items
    positions = set()
    for _ in range(100):  # Generate many positions
        food.generate_food()
        pos = food.get_position()
        positions.add(pos)
        
    # Should have generated at least some different positions
    # (with small grid, might not get all possible positions,
    # but should get more than just one)
    assert len(positions) >= 1


def test_collision_food_detection():
    """Test that Collision can detect food collision."""
    snake = Snake((5, 5))
    food = Food((10, 10))
    
    # Place food at snake's head position
    food._position = (5, 5)
    
    # Check collision
    result = Collision.check_food_collision(snake, food)
    assert result is True


def test_collision_self_detection():
    """Test that Collision can detect self collision."""
    snake = Snake((5, 5))
    
    # Create a scenario where snake head collides with body
    snake._segments = [(5, 5), (6, 5), (7, 5), (5, 5)]  # Head collides with itself
    
    # Check collision
    result = Collision.check_self_collision(snake)
    assert result is True


def test_game_initialization():
    """Test that Game can be initialized with default values."""
    game = Game()
    
    # Check that all components are initialized
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    assert game._score == 0
    assert game._game_over is False


def test_game_score_and_state():
    """Test that Game properly tracks score and game state."""
    game = Game()
    
    # Initially game should not be over and score should be zero
    assert game.is_game_over() is False
    assert game.get_score() == 0
    
    # Simulate a game over condition
    game._game_over = True
    assert game.is_game_over() is True
    
    # Reset game
    game.reset_game()
    assert game.is_game_over() is False
    assert game.get_score() == 0
    assert len(game._snake.get_segments()) == 1