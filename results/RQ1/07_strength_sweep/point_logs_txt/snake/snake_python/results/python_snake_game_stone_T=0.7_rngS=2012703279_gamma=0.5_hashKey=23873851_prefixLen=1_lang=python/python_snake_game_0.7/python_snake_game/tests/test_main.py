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
    """Test that the game initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert game.score == 0


def test_snake_movement():
    """Test that the snake can move correctly."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])  # Horizontal snake
    
    # Store initial state
    initial_segments = snake.segments[:]
    
    # Move the snake
    result = snake.move()
    
    # Check result
    assert result == "success"
    
    # Check that head moved and tail was removed
    expected_head = (6, 5)  # Moved right
    assert snake.head == expected_head
    
    # Check that segments were updated correctly
    expected_segments = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_segments


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake([(5, 5), (4, 5), (3, 5)])
    
    # Store initial state
    initial_segments = snake.segments[:]
    
    # Grow the snake
    result = snake.grow()
    
    # Check result
    assert result == "success"
    
    # Check that snake grew (added segment at tail)
    expected_segments = [(5, 5), (4, 5), (3, 5), (3, 5)]
    assert snake.segments == expected_segments


def test_food_generation():
    """Test that food generates at a valid position."""
    food = Food(10, 10)  # 10x10 grid
    
    # Generate new food
    result = food.generate_food()
    
    # Check result
    assert result == "success"
    
    # Check that position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_detection_with_food():
    """Test collision detection when snake eats food."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head
    
    # Check collision
    collision = Collision.check_food_collision(snake, food)
    
    assert collision is True


def test_collision_detection_without_food():
    """Test collision detection when snake does not eat food."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (6, 6)  # Place food away from snake head
    
    # Check collision
    collision = Collision.check_food_collision(snake, food)
    
    assert collision is False


def test_game_run_flow():
    """Test a basic game run flow."""
    game = Game(10, 10)
    
    # Store initial state
    initial_score = game.score
    initial_snake_segments = game.snake.segments[:]
    
    # Run one game cycle
    result = game.run_game()
    
    # Check result
    assert result == "success"
    
    # Score should remain unchanged (no food eaten)
    assert game.score == initial_score
    
    # Snake should have moved (head position changed)
    assert game.snake.segments != initial_snake_segments


def test_game_over_condition():
    """Test game over condition when snake hits boundary."""
    # Create a snake at the boundary
    snake = Snake([(0, 5)])  # Head at left edge
    food = Food(10, 10)
    
    # Create a game with small grid to force boundary collision
    game = Game(5, 5)
    game._snake = snake  # Override with our custom snake
    game._food = food
    
    # Run game cycle
    result = game.run_game()
    
    # Should detect game over due to boundary collision
    assert result == "game_over"


def test_game_over_condition_body_collision():
    """Test game over condition when snake collides with itself."""
    # Create a snake that will collide with itself
    snake = Snake([(5, 5), (6, 5), (7, 5), (7, 6), (7, 7), (6, 7), (5, 7), (4, 7), (4, 6), (4, 5), (5, 5)])
    food = Food(10, 10)
    
    # Create a game with small grid to force body collision
    game = Game(10, 10)
    game._snake = snake  # Override with our custom snake
    game._food = food
    
    # Run game cycle
    result = game.run_game()
    
    # Should detect game over due to body collision
    assert result == "game_over"