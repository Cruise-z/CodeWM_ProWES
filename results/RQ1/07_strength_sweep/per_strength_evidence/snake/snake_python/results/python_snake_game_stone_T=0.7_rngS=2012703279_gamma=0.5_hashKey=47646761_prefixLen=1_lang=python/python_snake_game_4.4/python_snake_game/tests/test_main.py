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
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.score == 0
    assert game.game_over is False
    
    # Verify game objects are created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake with initial position
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Verify initial position
    assert snake.head == (5, 5)
    assert snake.segments == initial_segments
    
    # Move the snake
    snake.move()
    
    # Verify new position after move
    assert snake.head == (6, 5)
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_snake_growth():
    """Test that snake grows when instructed."""
    initial_segments = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_segments)
    
    # Store original segments
    original_segments = snake.segments[:]
    
    # Grow the snake
    snake.grow()
    
    # Verify snake grew (added one segment at the end)
    assert len(snake.segments) == len(original_segments) + 1
    assert snake.segments[-1] == original_segments[-1]


def test_food_generation():
    """Test that food can be generated at random positions."""
    food = Food(20, 15, seed=42)
    
    # Verify initial position
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create game with small grid for easy testing
    game = Game(10, 10)
    
    # Test collision with food (should be false initially)
    assert not game._collision.check_collision(game._snake, game._food)
    
    # Test self collision (should be false initially)
    assert not game._collision.check_self_collision(game._snake)
    
    # Test boundary collision (should be false initially)
    assert not game._collision.check_boundary_collision(game._snake)
    
    # Manually place snake at boundary to test collision
    game._snake._segments = [(0, 5)]  # Head at left boundary
    assert game._collision.check_boundary_collision(game._snake)
    
    # Reset snake and test self collision
    game._snake.reset()
    game._snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head colliding with body
    assert game._collision.check_self_collision(game._snake)


def test_game_over_conditions():
    """Test that game over conditions are detected correctly."""
    game = Game(10, 10)
    
    # Test boundary collision
    game._snake._segments = [(0, 5)]  # Head at boundary
    assert game._collision.check_game_over(game._snake, game._food)
    
    # Reset and test self collision
    game._snake.reset()
    game._snake._segments = [(5, 5), (4, 5), (5, 5)]  # Head colliding with body
    assert game._collision.check_game_over(game._snake, game._food)


def test_score_increment():
    """Test that score increments when food is eaten."""
    game = Game(10, 10)
    
    # Store initial score
    initial_score = game.score
    
    # Manually make snake eat food (bypass normal game flow)
    game._snake._segments = [game._food.position]  # Snake head at food position
    
    # Simulate eating food
    if game._collision.check_collision(game._snake, game._food):
        game._snake.grow()
        game._food.generate_food()
        game._score += 1
    
    # Verify score increased
    assert game.score == initial_score + 1