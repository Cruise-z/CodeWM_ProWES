"""
Test suite for the Python Snake Game.

This module contains tests for the core game components including
game orchestration, snake movement, food generation, and collision detection.
"""

import pytest
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._board_width == 800
    assert game._board_height == 600
    assert game._score == 0
    assert game._game_running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    snake = Snake()
    
    assert snake is not None
    assert snake.segments == [(100, 100)]
    assert snake.head == (100, 100)
    assert snake._direction == "RIGHT"
    assert snake._growth_pending == 0


def test_snake_movement():
    """Test that the Snake moves correctly in different directions."""
    snake = Snake((100, 100))
    
    # Test moving right (default direction)
    snake.move()
    assert snake.head == (110, 100)
    
    # Test changing direction and moving
    snake.change_direction("UP")
    snake.move()
    assert snake.head == (110, 90)
    
    snake.change_direction("LEFT")
    snake.move()
    assert snake.head == (100, 90)
    
    snake.change_direction("DOWN")
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    snake = Snake((100, 100))
    
    # Initial state
    assert len(snake.segments) == 1
    assert snake._growth_pending == 0
    
    # Grow the snake
    snake.grow()
    assert snake._growth_pending == 1
    
    # Move once - should not remove tail yet
    snake.move()
    assert len(snake.segments) == 2
    assert snake._growth_pending == 0
    
    # Grow again
    snake.grow()
    assert snake._growth_pending == 1
    
    # Move again - should grow one more segment
    snake.move()
    assert len(snake.segments) == 3
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food()
    
    assert food is not None
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    assert food._board_width == 800
    assert food._board_height == 600


def test_food_generation():
    """Test that the Food generates at valid positions."""
    food = Food(800, 600)
    
    # Generate multiple foods and verify they're within bounds
    for _ in range(100):
        old_position = food.position
        food.generate_food()
        new_position = food.position
        
        # Verify new position is different from old
        assert new_position != old_position
        
        # Verify position is within board bounds (considering 10x10 grid)
        x, y = new_position
        assert 0 <= x < 800
        assert 0 <= y < 600
        assert x % 10 == 0
        assert y % 10 == 0


def test_collision_boundary():
    """Test that boundary collisions are detected correctly."""
    collision = Collision(800, 600)
    snake = Snake((0, 0))
    
    # Move snake outside boundary
    snake.change_direction("LEFT")
    snake.move()
    
    food = Food()
    result = collision.check_collision(snake, food)
    
    assert result == "BOUNDARY"


def test_collision_self():
    """Test that self-collisions are detected correctly."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    
    # Create a situation where snake head collides with body
    snake.change_direction("RIGHT")
    snake.move()  # Head moves to (110, 100)
    snake.change_direction("DOWN")
    snake.move()  # Head moves to (110, 110)
    snake.change_direction("LEFT")
    snake.move()  # Head moves to (100, 110)
    
    # Now move head back to (110, 100) - this would cause self collision
    snake.change_direction("UP")
    snake.move()
    
    food = Food()
    result = collision.check_collision(snake, food)
    
    assert result == "SELF"


def test_collision_food():
    """Test that food collisions are detected correctly."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    food = Food()
    
    # Place food at snake head position
    food._position = (100, 100)
    
    result = collision.check_collision(snake, food)
    
    assert result == "FOOD"


def test_collision_none():
    """Test that no collisions are detected when appropriate."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    food = Food()
    
    # Place food away from snake
    food._position = (200, 200)
    
    result = collision.check_collision(snake, food)
    
    assert result == "NONE"


def test_game_integration():
    """Test basic integration between game components."""
    game = Game()
    
    # Test initial state
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    
    # Test snake movement
    initial_head = game._snake.head
    game._snake.move()
    moved_head = game._snake.head
    assert moved_head != initial_head
    
    # Test food generation
    initial_food_pos = game._food.position
    game._food.generate_food()
    new_food_pos = game._food.position
    assert new_food_pos != initial_food_pos
    
    # Test collision detection
    collision_result = game._collision.check_collision(game._snake, game._food)
    assert collision_result in ["NONE", "BOUNDARY", "SELF", "FOOD"]