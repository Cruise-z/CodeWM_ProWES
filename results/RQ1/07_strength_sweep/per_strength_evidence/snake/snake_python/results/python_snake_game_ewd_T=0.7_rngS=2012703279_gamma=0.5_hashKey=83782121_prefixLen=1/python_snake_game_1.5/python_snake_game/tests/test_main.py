"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game object initializes correctly."""
    game = Game()
    
    assert game.score == 0
    assert game.game_over is False
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


def test_game_reset():
    """Test that the game resets properly."""
    game = Game()
    
    # Modify game state
    game._score = 10
    game._game_over = True
    game._snake._segments = [(50, 50), (30, 50), (10, 50)]
    
    # Reset the game
    game._reset_game()
    
    # Verify reset values
    assert game.score == 0
    assert game.game_over is False
    assert len(game._snake.segments) == 1
    assert game._snake.head == (100, 100)  # Default initial position
    assert game._speed == 10  # Default initial speed


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial state
    initial_segments = snake.segments.copy()
    
    # Move the snake
    snake.move()
    
    # Check that head moved one segment size to the right
    expected_head = (120, 100)
    assert snake.head == expected_head
    
    # Check that the tail follows the head (in this case, just one segment)
    assert len(snake.segments) == 1
    assert snake.segments[0] == expected_head


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Store initial state
    initial_length = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Check that snake grew by one segment
    assert len(snake.segments) == initial_length + 1
    
    # Check that the new segment is at the tail position
    tail_position = snake.segments[-1]
    assert tail_position == (100, 100)  # Tail should be at the original head position


def test_food_generation():
    """Test that food generates at a valid position."""
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Store initial position
    initial_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Check that position changed
    assert food.position != initial_position
    
    # Check that position is within bounds and aligned to grid
    x, y = food.position
    assert 0 <= x <= 780  # 800 - 20 = 780
    assert 0 <= y <= 580  # 600 - 20 = 580
    assert x % 20 == 0  # Aligned to 20px grid
    assert y % 20 == 0  # Aligned to 20px grid


def test_collision_detection():
    """Test collision detection between snake and food."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    food = Food(segment_size=20, screen_width=800, screen_height=600)
    
    # Place food at snake's head position
    food._position = (100, 100)
    
    collision = Collision(segment_size=20)
    
    # Check collision
    assert collision.check_collision(snake, food) is True
    
    # Move food away
    food._position = (200, 200)
    
    # Check no collision
    assert collision.check_collision(snake, food) is False


def test_self_collision():
    """Test that snake detects self-collision correctly."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Create a scenario where snake collides with itself
    # We'll manually add segments to simulate this
    snake._segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    collision = Collision(segment_size=20)
    
    # Check self collision
    assert collision.check_self_collision(snake) is True
    
    # Now create a snake that doesn't collide
    snake._segments = [(100, 100), (80, 100), (60, 100)]
    
    # Check no self collision
    assert collision.check_self_collision(snake) is False


def test_game_over_condition():
    """Test that the game properly detects self-collision and ends."""
    game = Game()
    
    # Manually set up a snake that will collide with itself
    game._snake._segments = [(100, 100), (80, 100), (60, 100), (100, 100)]
    
    # Simulate update game state
    game._update_game_state()
    
    # Check that game is over
    assert game.game_over is True


def test_score_increase():
    """Test that score increases when snake eats food."""
    game = Game()
    
    # Store initial score
    initial_score = game.score
    
    # Manually place food at snake head
    game._food._position = game._snake.head
    
    # Simulate eating food
    game._update_game_state()
    
    # Check score increased
    assert game.score == initial_score + 1
    
    # Check snake grew
    assert len(game._snake.segments) == 2  # Original + 1 new segment


def test_direction_change_prevention():
    """Test that snake prevents 180-degree turns."""
    snake = Snake(initial_position=(100, 100), initial_direction=(1, 0))
    
    # Try to reverse direction (should not change)
    snake.change_direction((-1, 0))
    
    # Direction should remain the same
    assert snake.direction == (1, 0)
    
    # Try to turn up (should change)
    snake.change_direction((0, -1))
    
    # Direction should now be up
    assert snake.direction == (0, -1)