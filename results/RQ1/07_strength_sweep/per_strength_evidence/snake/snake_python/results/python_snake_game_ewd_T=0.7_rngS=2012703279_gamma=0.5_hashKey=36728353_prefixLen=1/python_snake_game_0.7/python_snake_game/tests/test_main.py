"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic functions as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized without errors."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all required components are properly initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.screen is not None
    assert game.clock is not None
    
    # Verify default values
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_size == 20
    assert game.fps == 10
    assert game.score == 0
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.segments) == 1
    assert snake.segments[0] == (100, 100)
    assert snake.direction == (20, 0)  # Moving right
    
    # Move the snake
    snake.move()
    
    # Verify movement
    assert len(snake.segments) == 1  # Length remains the same
    assert snake.segments[0] == (120, 100)  # Head moved right


def test_snake_growth():
    """Test snake growth functionality."""
    # Create a snake instance
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    # Verify growth
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)  # New segment at tail position


def test_food_generation():
    """Test food generation functionality."""
    # Create a food instance
    food = Food(grid_size=20, screen_width=800, screen_height=600)
    
    # Verify initial food position
    food_pos = food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2
    
    # Generate new food
    old_pos = food.get_position()
    food.generate_food()
    new_pos = food.get_position()
    
    # Position should have changed
    assert old_pos != new_pos


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a collision detector
    collision = Collision(screen_width=800, screen_height=600, grid_size=20)
    
    # Test boundary collision - inside boundary
    assert not collision.check_boundary_collision((100, 100))
    
    # Test boundary collision - outside boundary
    assert collision.check_boundary_collision((-10, 100))
    assert collision.check_boundary_collision((810, 100))
    assert collision.check_boundary_collision((100, -10))
    assert collision.check_boundary_collision((100, 610))
    
    # Test self collision - no collision
    head = (100, 100)
    body = [(80, 100), (60, 100)]
    assert not collision.check_self_collision(head, body)
    
    # Test self collision - collision occurs
    body_with_collision = [(80, 100), (100, 100)]
    assert collision.check_self_collision(head, body_with_collision)
    
    # Test food collision - no collision
    food_pos = (120, 100)
    assert not collision.check_food_collision(head, food_pos)
    
    # Test food collision - collision occurs
    food_pos = (100, 100)
    assert collision.check_food_collision(head, food_pos)


def test_game_integration():
    """Test integration of core game components."""
    # Create a game instance
    game = Game(screen_width=400, screen_height=300, grid_size=20, fps=5)
    
    # Verify game state
    assert game.screen_width == 400
    assert game.screen_height == 300
    assert game.grid_size == 20
    assert game.fps == 5
    
    # Verify component initialization
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify snake initial state
    assert game.snake.get_head_position() == (100, 100)
    assert len(game.snake.get_all_positions()) == 1
    
    # Verify food initial position
    food_pos = game.food.get_position()
    assert isinstance(food_pos, tuple)
    assert len(food_pos) == 2