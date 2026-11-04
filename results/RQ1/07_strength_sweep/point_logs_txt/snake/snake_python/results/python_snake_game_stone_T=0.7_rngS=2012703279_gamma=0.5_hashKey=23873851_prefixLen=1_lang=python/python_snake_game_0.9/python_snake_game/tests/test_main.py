"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and one small core rule work correctly.
It focuses on the integration between the main components without UI dependencies.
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
    
    # Move the snake
    result = snake.move()
    
    # Verify movement was successful
    assert result == "success"
    
    # Verify head moved right (as per initial direction)
    expected_head = (6, 10)
    assert snake.head == expected_head
    
    # Verify the body shifted accordingly
    expected_segments = [(6, 10), (5, 10), (4, 10)]
    assert snake.segments == expected_segments


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake([(5, 10), (4, 10), (3, 10)])
    
    # Store initial state
    initial_length = len(snake.segments)
    
    # Grow the snake
    result = snake.grow()
    
    # Verify growth was successful
    assert result == "success"
    
    # Verify the snake grew by one segment
    assert len(snake.segments) == initial_length + 1
    
    # Verify the new segment is at the tail position
    tail = snake.segments[-1]
    assert tail == (3, 10)


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(20, 15)
    
    # Generate new food
    result = food.generate_food()
    
    # Verify generation was successful
    assert result == "success"
    
    # Verify food position is within grid bounds
    x, y = food.position
    assert 0 <= x < 20
    assert 0 <= y < 15


def test_collision_detection_with_food():
    """Test collision detection when snake eats food."""
    snake = Snake([(5, 10)])
    food = Food(20, 15)
    food._position = (5, 10)  # Place food where snake head is
    
    # Check collision
    collision = Collision.check_food_collision(snake, food)
    
    # Verify collision occurred
    assert collision is True


def test_collision_detection_with_boundary():
    """Test collision detection when snake hits boundary."""
    snake = Snake([(0, 10)])  # Head at left boundary
    food = Food(20, 15)
    
    # Check collision
    collision = Collision.check_collision(snake, food, 20, 15)
    
    # Verify collision occurred
    assert collision is True


def test_collision_detection_with_self():
    """Test collision detection when snake collides with itself."""
    snake = Snake([(5, 10), (4, 10), (5, 10)])  # Head collides with body
    food = Food(20, 15)
    
    # Check collision
    collision = Collision.check_collision(snake, food, 20, 15)
    
    # Verify collision occurred
    assert collision is True


def test_game_run_flow():
    """Test a simple game run flow."""
    game = Game(20, 15)
    
    # Store initial state
    initial_score = game.score
    initial_snake_length = len(game.snake.segments)
    
    # Run one iteration of the game
    result = game.run_game()
    
    # Verify game ran successfully
    assert result == "success"
    
    # Verify score didn't change (no food eaten)
    assert game.score == initial_score
    
    # Verify snake moved (length unchanged but head moved)
    assert len(game.snake.segments) == initial_snake_length
    
    # Verify snake head moved
    assert game.snake.head != (5, 10)  # Default initial head position


def test_game_over_condition():
    """Test that game returns 'game_over' when collision occurs."""
    # Create a snake that will hit the boundary
    snake = Snake([(0, 10)])  # Head at left boundary
    food = Food(20, 15)
    
    # Create game with this snake
    game = Game(20, 15)
    game._snake = snake
    game._food = food
    
    # Run game
    result = game.run_game()
    
    # Verify game over condition
    assert result == "game_over"