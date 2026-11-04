"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the
specified protocol and design constraints.
"""

import pygame
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_runtime_wiring():
    """Test that the game can be instantiated and run without errors."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), patch('pygame.display.set_mode'), patch('pygame.display.flip'):
        # Create a game instance
        game = Game()
        
        # Verify that the game has the expected attributes
        assert hasattr(game, '_screen_size')
        assert hasattr(game, '_grid_size')
        assert hasattr(game, '_snake')
        assert hasattr(game, '_food')
        assert hasattr(game, '_boundaries')
        assert hasattr(game, '_score')
        assert hasattr(game, '_game_over')
        assert hasattr(game, '_clock')
        assert hasattr(game, '_screen')


def test_snake_food_collision_detection():
    """Test the core rule of snake-food collision detection."""
    # Create a snake at position (20, 20)
    snake = Snake((20, 20))
    
    # Create food at the same position
    food = Food((40, 30), 20)
    food._position = (20, 20)
    
    # Check collision - should be True
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is True
    
    # Move snake away and check again - should be False
    snake.move()
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is False


def test_snake_boundary_collision():
    """Test snake boundary collision detection."""
    # Create a snake at the edge of the screen
    snake = Snake((0, 0))
    
    # Create boundaries
    boundaries = (800, 600)
    
    # Check collision - should be True since snake is at (0,0) and boundaries are (800,600)
    collision_result = Collision.check_snake_boundary_collision(snake, boundaries)
    assert collision_result is True
    
    # Create a snake in valid bounds
    snake_valid = Snake((100, 100))
    
    # Check collision - should be False
    collision_result = Collision.check_snake_boundary_collision(snake_valid, boundaries)
    assert collision_result is False


def test_snake_self_collision():
    """Test snake self collision detection."""
    # Create a snake with two segments at the same position (simulating self collision)
    snake = Snake((20, 20))
    snake._segments = [(20, 20), (20, 20)]  # Two segments at the same position
    
    # Check collision - should be True
    collision_result = Collision.check_snake_self_collision(snake)
    assert collision_result is True
    
    # Create a snake with no self collision
    snake_no_collision = Snake((20, 20))
    snake_no_collision._segments = [(20, 20), (40, 20)]  # Two segments at different positions
    
    # Check collision - should be False
    collision_result = Collision.check_snake_self_collision(snake_no_collision)
    assert collision_result is False


def test_game_initialization():
    """Test that the game initializes correctly."""
    with patch('pygame.display.set_mode'), patch('pygame.display.flip'):
        game = Game((800, 600))
        
        # Verify that the game was initialized properly
        assert game._screen_size == (800, 600)
        assert game._grid_size == (40, 30)  # 800//20, 600//20
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert game._boundaries == (800, 600)
        assert game._score == 0
        assert game._game_over is False


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake((20, 20))
    
    # Initial position
    initial_segments = snake.segments
    assert initial_segments == [(20, 20)]
    
    # Move snake
    snake.move()
    
    # After moving, head should be at (40, 20) and tail should be removed
    updated_segments = snake.segments
    assert updated_segments == [(40, 20)]


def test_snake_growth():
    """Test that the snake grows correctly when eating food."""
    snake = Snake((20, 20))
    
    # Initial position
    initial_segments = snake.segments
    assert initial_segments == [(20, 20)]
    
    # Grow snake
    snake.grow()
    snake.move()
    
    # After growing and moving, should have two segments
    updated_segments = snake.segments
    assert len(updated_segments) == 2
    assert updated_segments[0] == (40, 20)  # New head
    assert updated_segments[1] == (20, 20)  # Old head becomes tail


def test_food_generation():
    """Test that food can be generated."""
    food = Food((40, 30), 20)
    
    # Verify food has a position
    assert hasattr(food, '_position')
    
    # Generate new food
    food._generate_food()
    
    # Position should be set
    assert food.position is not None


def test_direction_change():
    """Test that snake direction can be changed."""
    snake = Snake((20, 20))
    
    # Initial direction
    initial_direction = snake._direction
    assert initial_direction == (1, 0)  # Moving right
    
    # Change direction to up
    snake.change_direction((0, -1))
    new_direction = snake._direction
    assert new_direction == (0, -1)
    
    # Try to reverse direction (should not change)
    snake.change_direction((0, 1))
    unchanged_direction = snake._direction
    assert unchanged_direction == (0, -1)  # Should remain unchanged


def test_collision_detection():
    """Test all collision types together."""
    # Test snake-food collision
    snake = Snake((20, 20))
    food = Food((40, 30), 20)
    food._position = (20, 20)
    
    result = Collision.check_collision(snake, food, (800, 600))
    assert result is True
    
    # Test boundary collision
    snake = Snake((0, 0))
    result = Collision.check_collision(snake, food, (800, 600))
    assert result is True
    
    # Test self collision
    snake = Snake((20, 20))
    snake._segments = [(20, 20), (20, 20)]
    result = Collision.check_collision(snake, food, (800, 600))
    assert result is True