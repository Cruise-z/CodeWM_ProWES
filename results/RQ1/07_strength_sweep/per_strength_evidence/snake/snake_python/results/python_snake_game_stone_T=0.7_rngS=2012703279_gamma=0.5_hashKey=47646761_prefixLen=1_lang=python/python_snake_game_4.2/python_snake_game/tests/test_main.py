"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, following the protocol requirements.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game, Game)


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    assert snake is not None
    assert isinstance(snake, Snake)
    assert snake.head == (100, 100)
    assert snake.segments == [(100, 100)]
    assert snake._direction == "RIGHT"


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food()
    
    assert food is not None
    assert isinstance(food, Food)
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class can be initialized correctly."""
    collision = Collision()
    
    assert collision is not None
    assert isinstance(collision, Collision)


def test_snake_movement():
    """Test that the snake can move in the correct direction."""
    snake = Snake((100, 100))
    
    # Move right initially
    snake.move()
    assert snake.head == (110, 100)
    
    # Change direction and move
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (110, 90)
    
    # Move left
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (100, 90)
    
    # Move down
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that the snake can grow when instructed."""
    snake = Snake((100, 100))
    
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    snake.move()
    
    # Length should have increased
    assert len(snake.segments) == initial_length + 1
    assert snake.segments[-1] == (100, 100)  # Tail should be at previous head position


def test_food_regeneration():
    """Test that food can be regenerated at a new position."""
    food = Food(800, 600)
    
    initial_position = food.position
    
    # Regenerate food
    food.regenerate([(100, 100)])
    
    # Position should be different
    assert food.position != initial_position


def test_boundary_collision():
    """Test that boundary collisions are detected correctly."""
    collision = Collision(800, 600)
    
    # Test inside boundaries - should not collide
    assert not collision.check_boundary_collision((100, 100))
    
    # Test boundary collisions
    assert collision.check_boundary_collision((-10, 100))  # Left boundary
    assert collision.check_boundary_collision((810, 100))  # Right boundary
    assert collision.check_boundary_collision((100, -10))  # Top boundary
    assert collision.check_boundary_collision((100, 610))  # Bottom boundary


def test_self_collision():
    """Test that self-collisions are detected correctly."""
    collision = Collision(800, 600)
    
    # Create a snake that will collide with itself
    snake = Snake((100, 100))
    snake.change_direction("RIGHT")
    snake.move()  # Head moves to (110, 100)
    snake.change_direction("DOWN")
    snake.move()  # Head moves to (110, 110)
    snake.change_direction("LEFT")
    snake.move()  # Head moves to (100, 110)
    
    # This creates a situation where head would collide with segment at (110, 100)
    # But for simplicity, we'll directly test a known collision
    segments = [(100, 100), (110, 100), (110, 110)]
    head_position = (110, 100)
    
    assert collision.check_self_collision(head_position, segments)


def test_food_collision():
    """Test that food collisions are detected correctly."""
    collision = Collision(800, 600)
    
    # Create head and food positions
    head_position = (100, 100)
    food_position = (100, 100)
    
    # Should detect collision
    assert collision.check_food_collision(head_position, food_position)
    
    # Should not detect collision when positions don't match
    food_position = (200, 200)
    assert not collision.check_food_collision(head_position, food_position)


def test_game_integration():
    """Test basic integration between game components."""
    game = Game(800, 600)
    
    # Verify game components are properly instantiated
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify initial game state
    assert not game._game_over
    assert game._score == 0
    assert game._snake.head == (100, 100)
    
    # Verify that we can call methods without errors
    initial_segments = game._snake.segments.copy()
    
    # Simulate a single movement
    game._snake.move()
    
    # Verify snake moved
    assert game._snake.head != (100, 100)
    
    # Reset the snake for next test
    game._snake.reset()
    
    assert game._snake.head == (100, 100)
    assert len(game._snake.segments) == 1