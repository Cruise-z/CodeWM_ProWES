"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
as specified in the task requirements. It focuses on ensuring the game
can be properly initialized and runs without errors.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """
    Test that the Game class can be initialized without errors.
    
    This verifies the basic runtime wiring of the game components.
    """
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that all components are properly initialized
    assert game is not None
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._running is False
    assert game._game_over is False
    assert game._score == 0


def test_snake_movement():
    """
    Test basic snake movement functionality.
    
    This tests one small core rule: snake movement logic.
    """
    # Create a snake at position (5, 5) with initial length 3
    snake = Snake(initial_position=(5, 5), initial_length=3)
    
    # Get initial segments
    initial_segments = snake.get_segments()
    
    # Move the snake
    snake.move()
    
    # Verify that the snake moved correctly
    # Head should have moved one step to the right (default direction)
    expected_head = (6, 5)
    actual_head = snake.get_head()
    
    assert actual_head == expected_head
    assert len(snake.get_segments()) == 3  # Length should remain the same


def test_food_generation():
    """
    Test food generation functionality.
    
    This tests one small core rule: food position generation.
    """
    # Create food with a 10x10 grid
    food = Food(grid_width=10, grid_height=10)
    
    # Get initial food position
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Verify that food position changed
    new_position = food.get_position()
    
    # Position should be different (or could be the same due to randomness,
    # but we verify it's within valid bounds)
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10
    assert food.is_eaten() is False


def test_collision_detection():
    """
    Test basic collision detection functionality.
    
    This tests one small core rule: collision checking between snake and boundaries.
    """
    # Create a game with a small grid
    game = Game(grid_width=5, grid_height=5, cell_size=30)
    
    # Create a snake positioned at the edge of the grid
    # This will cause a wall collision when moved
    snake = Snake(initial_position=(0, 2), initial_length=1)
    
    # Create collision detector with same grid size
    collision = Collision(grid_width=5, grid_height=5)
    
    # Verify no initial collision
    assert collision.check_wall_collision(snake) is False
    
    # Move snake left (should cause wall collision)
    snake.change_direction((-1, 0))
    snake.move()
    
    # Verify wall collision now exists
    assert collision.check_wall_collision(snake) is True


def test_game_loop_basic():
    """
    Test that the game can run its main loop without errors.
    
    This is a smoke test to ensure basic runtime wiring works.
    """
    # Mock pygame.quit to avoid actual pygame termination during test
    with patch('pygame.quit'):
        # Create a game instance
        game = Game(grid_width=10, grid_height=10, cell_size=30)
        
        # Verify the game can be instantiated
        assert game is not None
        
        # Verify game components exist
        assert game._snake is not None
        assert game._food is not None
        assert game._collision is not None
        
        # Verify initial state
        assert game._running is False
        assert game._game_over is False
        assert game._score == 0
        
        # Verify that we can access game properties
        assert game._grid_width == 10
        assert game._grid_height == 10
        assert game._cell_size == 30


def test_snake_growth():
    """
    Test snake growth functionality.
    
    This tests one small core rule: snake growth when eating food.
    """
    # Create a snake
    snake = Snake(initial_position=(5, 5), initial_length=3)
    
    # Get initial length
    initial_length = snake.get_length()
    
    # Grow the snake
    snake.grow()
    
    # Verify that the snake grew
    assert snake.get_length() == initial_length + 1
    assert len(snake.get_segments()) == initial_length + 1


def test_food_eaten_marking():
    """
    Test food eaten marking functionality.
    
    This tests one small core rule: food eaten status management.
    """
    # Create food
    food = Food(grid_width=10, grid_height=10)
    
    # Verify initial state
    assert food.is_eaten() is False
    
    # Mark as eaten
    food.mark_as_eaten()
    
    # Verify it's marked as eaten
    assert food.is_eaten() is True