"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the
specified protocol requirements.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(grid_width=10, grid_height=8)
    
    assert game._grid_width == 10
    assert game._grid_height == 8
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """Test that the Snake class moves correctly."""
    initial_positions = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_positions)
    
    # Test initial state
    assert snake.segments == initial_positions
    assert snake.head == (5, 5)
    assert snake.get_direction() == (1, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # After moving right, positions should shift
    expected_positions = [(6, 5), (5, 5), (4, 5)]
    assert snake.segments == expected_positions
    assert snake.head == (6, 5)


def test_snake_growth():
    """Test that the Snake class grows correctly."""
    initial_positions = [(5, 5), (4, 5), (3, 5)]
    snake = Snake(initial_positions)
    
    # Record initial state
    initial_segments = snake.segments[:]
    
    # Grow the snake
    snake.grow()
    
    # Should have one more segment at the tail
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Tail should be duplicated


def test_food_generation():
    """Test that the Food class generates food at valid positions."""
    food = Food(grid_width=10, grid_height=8)
    
    # Initial position should be set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Generate new food
    old_position = food.position
    food.generate_food()
    
    # New position should be different (probabilistically)
    # Just check it's still within bounds
    assert 0 <= food.position[0] < 10
    assert 0 <= food.position[1] < 8


def test_collision_detection_wall():
    """Test collision detection when snake hits wall."""
    snake = Snake([(0, 0)])  # Head at edge
    food = Food(10, 10)
    results = Collision.check_collision(snake, food, 10, 10)
    
    assert results["head_hit_wall"] is True
    assert results["head_hit_self"] is False
    assert results["head_eats_food"] is False


def test_collision_detection_self():
    """Test collision detection when snake hits itself."""
    snake = Snake([(5, 5), (4, 5), (5, 5)])  # Head collides with body
    food = Food(10, 10)
    results = Collision.check_collision(snake, food, 10, 10)
    
    assert results["head_hit_wall"] is False
    assert results["head_hit_self"] is True
    assert results["head_eats_food"] is False


def test_collision_detection_food():
    """Test collision detection when snake eats food."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)  # Put food at snake head position
    results = Collision.check_collision(snake, food, 10, 10)
    
    assert results["head_hit_wall"] is False
    assert results["head_hit_self"] is False
    assert results["head_eats_food"] is True


def test_game_over_conditions():
    """Test that game over is properly detected."""
    # Test wall collision
    snake = Snake([(0, 0)])
    food = Food(10, 10)
    assert Collision.check_game_over(snake, food, 10, 10) is True
    
    # Test self collision
    snake = Snake([(5, 5), (4, 5), (5, 5)])
    assert Collision.check_game_over(snake, food, 10, 10) is True
    
    # Test no collision
    snake = Snake([(5, 5)])
    assert Collision.check_game_over(snake, food, 10, 10) is False


def test_food_eaten_check():
    """Test that food eaten detection works correctly."""
    snake = Snake([(5, 5)])
    food = Food(10, 10)
    food._position = (5, 5)
    
    assert Collision.check_food_eaten(snake, food) is True
    
    # Move food away
    food._position = (6, 5)
    assert Collision.check_food_eaten(snake, food) is False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.quit')
def test_game_run(mock_quit, mock_clock, mock_display, mock_init):
    """Test that the game can be initialized and run (without actually rendering)."""
    # Mock pygame functions to avoid actual graphics initialization
    mock_display.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    game = Game(grid_width=10, grid_height=8)
    
    # We can't easily test the full run_game without a real pygame context
    # But we can verify the initialization works
    assert game._grid_width == 10
    assert game._grid_height == 8
    assert game._game_over is False
    assert game._score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    
    # Test property access
    assert game.game_over is False
    assert game.score == 0