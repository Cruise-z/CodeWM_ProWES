"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_grid_width')
    assert hasattr(game, '_grid_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_game_over')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_segments')
    assert hasattr(snake, '_direction')
    assert len(snake.segments) > 0


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(20, 15)
    assert food is not None
    assert hasattr(food, '_grid_width')
    assert hasattr(food, '_grid_height')
    assert hasattr(food, '_position')


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Collision class is static, so no instantiation needed
    assert Collision is not None


def test_game_state_access():
    """Test that the game state can be accessed properly."""
    game = Game()
    state = game.get_game_state()
    assert isinstance(state, dict)
    assert 'snake_segments' in state
    assert 'food_position' in state
    assert 'game_over' in state


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal line
    initial_segments = snake.segments[:]
    
    # Move snake right
    snake.move()
    new_segments = snake.segments
    
    # Check that head moved right and tail followed
    expected_head = (6, 5)
    assert new_segments[0] == expected_head
    assert new_segments[1] == initial_segments[0]
    assert new_segments[2] == initial_segments[1]


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    new_length = len(snake.segments)
    
    # Check that snake grew by one segment
    assert new_length == initial_length + 1
    assert snake.segments[-1] == snake.segments[-2]  # Last segment should be duplicated


def test_food_generation():
    """Test that food generation works correctly."""
    food = Food(20, 15)
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    new_position = food.position
    
    # Check that position changed
    assert initial_position != new_position


def test_collision_detection():
    """Test that collision detection works correctly."""
    # Create a snake and food
    snake = Snake([(5, 5)])
    food = Food(20, 15)
    food._position = (5, 5)  # Place food at snake head
    
    # Check collision when snake eats food
    collision_result = Collision.check_collision(snake, food, 20, 15)
    assert collision_result == "food"
    
    # Place snake at wall position
    snake = Snake([(20, 5)])  # Beyond right boundary
    collision_result = Collision.check_collision(snake, food, 20, 15)
    assert collision_result == "wall"
    
    # Place snake at self collision position
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    collision_result = Collision.check_collision(snake, food, 20, 15)
    assert collision_result == "self"
    
    # No collision case
    snake = Snake([(5, 5)])
    food._position = (10, 10)  # Different position
    collision_result = Collision.check_collision(snake, food, 20, 15)
    assert collision_result == "none"


def test_game_reset():
    """Test that game reset functionality works correctly."""
    game = Game()
    
    # Change game state
    game.change_snake_direction((0, 1))  # Change direction
    game._game_over = True
    
    # Reset game
    game.reset_game()
    
    # Check that game state was reset
    assert game._game_over is False
    assert game._snake.segments == [(5, 10), (4, 10), (3, 10)]  # Default position
    assert game._snake._direction == (1, 0)  # Default direction


def test_runtime_wiring():
    """Test that all modules can be imported and work together."""
    # These imports should not raise exceptions
    from python_snake_game import Game, Snake, Food, Collision
    
    # Test that we can create instances
    game = Game()
    snake = Snake()
    food = Food(20, 15)
    collision = Collision
    
    # Test basic interactions
    assert game.get_game_state() is not None
    assert snake.segments is not None
    assert food.position is not None
    assert collision is not None