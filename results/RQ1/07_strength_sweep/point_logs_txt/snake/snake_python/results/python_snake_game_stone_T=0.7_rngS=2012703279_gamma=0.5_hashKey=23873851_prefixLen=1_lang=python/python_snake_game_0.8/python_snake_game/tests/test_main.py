"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It tests the integration between the main components without requiring a GUI.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.score == 0


def test_snake_movement():
    """Test that the snake can move correctly."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])  # Horizontal snake
    
    # Store initial state
    initial_segments = snake.segments[:]
    initial_head = snake.head
    
    # Move the snake
    result = snake.move()
    
    # Verify movement
    assert result == "success"
    assert len(snake.segments) == 3  # Same length after move
    assert snake.head == (6, 10)  # Head moved right
    assert snake.segments[1] == initial_head  # Old head becomes new segment


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    
    # Store initial state
    initial_segments = snake.segments[:]
    
    # Grow the snake
    result = snake.grow()
    
    # Verify growth
    assert result == "success"
    assert len(snake.segments) == 4  # One more segment
    assert snake.segments[-1] == initial_segments[-1]  # New segment at tail


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(20, 15)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation
    assert result == "success"
    assert food.position != initial_position  # New position


def test_collision_detection_with_food():
    """Test that collision detection works when snake eats food."""
    snake = Snake([(5, 10)])
    food = Food(20, 15)
    food._position = (5, 10)  # Place food where snake is
    
    # Check collision
    collision_result = Collision.check_food_collision(snake, food)
    
    assert collision_result is True


def test_collision_detection_with_boundary():
    """Test that collision detection works when snake hits boundary."""
    snake = Snake([(0, 10)])  # Snake head at left boundary
    food = Food(20, 15)
    
    # Check collision
    collision_result = Collision.check_collision(snake, food, 20, 15)
    
    assert collision_result is True


def test_collision_detection_with_self():
    """Test that collision detection works when snake hits itself."""
    snake = Snake([(5, 10), (4, 10), (5, 10)])  # Self-collision
    food = Food(20, 15)
    
    # Check collision
    collision_result = Collision.check_collision(snake, food, 20, 15)
    
    assert collision_result is True


def test_game_run_flow():
    """Test the basic game run flow with simple conditions."""
    game = Game(20, 15)
    
    # Test initial state
    assert game.score == 0
    
    # Run one iteration
    result = game.run_game()
    
    # Should succeed
    assert result == "success"
    
    # Score should remain unchanged (no food eaten)
    assert game.score == 0