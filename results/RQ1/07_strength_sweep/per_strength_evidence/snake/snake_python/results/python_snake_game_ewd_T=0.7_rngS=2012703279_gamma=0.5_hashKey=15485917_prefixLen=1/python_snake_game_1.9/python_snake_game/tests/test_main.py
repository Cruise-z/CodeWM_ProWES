"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    assert game is not None
    assert hasattr(game, '_screen_width')
    assert hasattr(game, '_screen_height')
    assert hasattr(game, '_snake')
    assert hasattr(game, '_food')
    assert hasattr(game, '_score')
    assert hasattr(game, '_game_running')


def test_snake_initialization():
    """Test that the Snake class can be initialized properly."""
    snake = Snake()
    assert snake is not None
    assert hasattr(snake, '_position')
    assert hasattr(snake, '_direction')
    assert hasattr(snake, '_growth_pending')
    assert hasattr(snake, '_segment_size')


def test_food_initialization():
    """Test that the Food class can be initialized properly."""
    food = Food(800, 600)
    assert food is not None
    assert hasattr(food, '_screen_width')
    assert hasattr(food, '_screen_height')
    assert hasattr(food, '_segment_size')
    assert hasattr(food, '_position')


def test_collision_initialization():
    """Test that the Collision class can be initialized properly."""
    # Collision is a static class, so we just verify it exists
    assert Collision is not None


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((100, 100))
    
    # Check initial position
    assert snake.head_position == (100, 100)
    
    # Move the snake
    snake.move()
    
    # Check new position (should move right by default)
    assert snake.head_position == (120, 100)


def test_snake_growth():
    """Test snake growth functionality."""
    snake = Snake((100, 100))
    
    # Check initial length
    assert len(snake.position) == 1
    
    # Grow the snake
    snake.grow()
    
    # Move to trigger growth
    snake.move()
    
    # Check that snake has grown
    assert len(snake.position) == 2


def test_food_generation():
    """Test food generation functionality."""
    food = Food(800, 600)
    
    # Store initial position
    old_position = food.position
    
    # Generate new food
    food.generate_food()
    
    # Position should have changed
    assert food.position != old_position


def test_wall_collision():
    """Test wall collision detection."""
    # Test collision with left wall
    collision = Collision.check_wall_collision((-1, 100), 800, 600)
    assert collision is True
    
    # Test collision with top wall
    collision = Collision.check_wall_collision((100, -1), 800, 600)
    assert collision is True
    
    # Test collision with right wall
    collision = Collision.check_wall_collision((800, 100), 800, 600)
    assert collision is True
    
    # Test collision with bottom wall
    collision = Collision.check_wall_collision((100, 600), 800, 600)
    assert collision is True
    
    # Test no collision
    collision = Collision.check_wall_collision((100, 100), 800, 600)
    assert collision is False


def test_snake_food_collision():
    """Test snake-food collision detection."""
    snake_positions = [(100, 100)]
    food_position = (100, 100)
    
    collision = Collision.check_snake_collision(snake_positions, food_position)
    assert collision is True
    
    # Test no collision
    food_position = (200, 200)
    collision = Collision.check_snake_collision(snake_positions, food_position)
    assert collision is False


def test_snake_self_collision():
    """Test snake self-collision detection."""
    # Test no self collision (single segment)
    snake_positions = [(100, 100)]
    collision = Collision.check_self_collision(snake_positions)
    assert collision is False
    
    # Test no self collision (two segments, not colliding)
    snake_positions = [(100, 100), (120, 100)]
    collision = Collision.check_self_collision(snake_positions)
    assert collision is False
    
    # Test self collision (head collides with body)
    snake_positions = [(100, 100), (120, 100), (100, 100)]
    collision = Collision.check_self_collision(snake_positions)
    assert collision is True


def test_game_integration():
    """Test integration between game components."""
    # This is a minimal test to ensure components work together
    game = Game(800, 600)
    
    # Verify that game components are properly initialized
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    
    # Test that the game can be instantiated without errors
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._score == 0
    assert game._game_running is False