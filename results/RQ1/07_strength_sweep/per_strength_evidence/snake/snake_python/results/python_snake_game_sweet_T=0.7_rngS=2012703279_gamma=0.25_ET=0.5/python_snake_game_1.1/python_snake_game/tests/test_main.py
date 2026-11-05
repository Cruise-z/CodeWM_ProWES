"""
Test suite for the Python Snake Game.

This module contains tests for the core game functionality,
ensuring proper runtime wiring and basic game rules are working.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_run_success():
    """Test successful game execution."""
    game = Game()
    
    result = game.run_game()
    
    assert result == "success"
    assert game.game_over is False


def test_game_boundary_collision():
    """Test game over when snake hits boundary."""
    # Create a snake at the boundary
    snake = Snake([(0, 0)])  # Head at boundary
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Replace game components with our test ones
    game = Game()
    game._snake = snake
    game._food = food
    game._collision = collision
    
    result = game.run_game()
    
    assert result == "game_over"
    assert game.game_over is True


def test_game_self_collision():
    """Test game over when snake collides with itself."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (6, 5), (6, 6), (5, 6), (5, 5)])  # Head collides with body
    food = Food(10, 10)
    collision = Collision(10, 10)
    
    # Replace game components with our test ones
    game = Game()
    game._snake = snake
    game._food = food
    game._collision = collision
    
    result = game.run_game()
    
    assert result == "game_over"
    assert game.game_over is True


def test_game_food_collision():
    """Test snake grows and score increases when eating food."""
    # Create a snake that will eat food
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    # Position food where snake head is
    food._position = (5, 5)
    collision = Collision(10, 10)
    
    # Replace game components with our test ones
    game = Game()
    game._snake = snake
    game._food = food
    game._collision = collision
    
    initial_score = game.score
    initial_segments = len(snake.segments)
    
    result = game.run_game()
    
    assert result == "success"
    assert game.game_over is False
    assert game.score == initial_score + 1
    assert len(snake.segments) == initial_segments + 1


def test_snake_movement():
    """Test snake movement logic."""
    snake = Snake([(5, 5)])
    
    # Store initial position
    initial_head = snake.head
    
    # Move snake
    snake.move()
    
    # Check that head moved one step in default direction (right)
    expected_head = (6, 5)  # Right direction (1, 0)
    assert snake.head == expected_head
    assert snake.segments[0] == expected_head


def test_snake_growth():
    """Test snake growth logic."""
    snake = Snake([(5, 5)])
    
    initial_segments = len(snake.segments)
    
    # Grow snake
    snake.grow()
    
    assert len(snake.segments) == initial_segments + 1
    assert snake.segments[-1] == (5, 5)  # Tail should be at last segment position


def test_food_generation():
    """Test food generation logic."""
    food = Food(10, 10)
    
    initial_position = food.position
    
    # Generate new food
    new_position = food.generate_food()
    
    # New position should be different from initial
    assert new_position != initial_position
    # Position should be within grid bounds
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10


def test_collision_detection():
    """Test collision detection logic."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Food at same position as snake head
    collision = Collision(10, 10)
    
    # Check collision with food
    assert collision.check_collision(snake, food) is True
    
    # Check boundary collision (snake head at boundary)
    boundary_snake = Snake([(0, 5)])  # Head at left boundary
    assert collision.check_boundary_collision(boundary_snake) is True
    
    # Check self collision (snake head collides with body)
    self_collision_snake = Snake([(5, 5), (6, 5), (5, 5)])  # Head collides with body
    assert collision.check_self_collision(self_collision_snake) is True