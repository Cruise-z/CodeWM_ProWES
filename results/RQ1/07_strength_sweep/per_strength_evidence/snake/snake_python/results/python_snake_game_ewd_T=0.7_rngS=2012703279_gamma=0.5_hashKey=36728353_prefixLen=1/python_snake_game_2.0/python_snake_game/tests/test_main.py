"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game can be properly
initialized and that core game logic works as expected.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game attributes are set correctly
    assert game.get_score() == 0
    assert game.is_game_over() is False
    
    # Verify that game objects are properly created
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    
    # Verify grid dimensions
    assert game._grid_width == 40
    assert game._grid_height == 30
    assert game._segment_size == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.get_length() == 1
    assert snake.get_head_position() == initial_position
    
    # Move the snake and verify position changes
    snake.move()
    new_head_position = snake.get_head_position()
    
    # Snake should have moved right by segment size (20 pixels)
    expected_position = (120, 100)
    assert new_head_position == expected_position
    
    # Verify snake grew in length
    assert snake.get_length() == 1


def test_food_generation():
    """Test food generation functionality."""
    # Create food with a simple grid
    grid_size = (10, 10)
    food = Food(grid_size)
    
    # Verify initial food position
    position = food.get_position()
    assert isinstance(position, tuple)
    assert len(position) == 2
    
    # Verify food position is within grid bounds
    x, y = position
    assert 0 <= x < grid_size[0] * 20  # 20 is segment size
    assert 0 <= y < grid_size[1] * 20


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector with a simple grid
    grid_size = (10, 10)
    collision = Collision(grid_size)
    
    # Test boundary collision - position outside grid
    outside_position = (-10, 50)
    assert collision.check_boundary_collision(outside_position) is True
    
    # Test boundary collision - position inside grid
    inside_position = (50, 50)
    assert collision.check_boundary_collision(inside_position) is False
    
    # Test food collision - same position
    head_position = (100, 100)
    food_position = (100, 100)
    assert collision.check_food_collision(head_position, food_position) is True
    
    # Test food collision - different positions
    head_position = (100, 100)
    food_position = (120, 100)
    assert collision.check_food_collision(head_position, food_position) is False


def test_runtime_wiring():
    """Test basic runtime wiring by creating and running a minimal game."""
    # Initialize pygame (needed for some tests)
    pygame.init()
    
    try:
        # Create a minimal game instance
        game = Game(window_width=400, window_height=300, grid_width=20, grid_height=15)
        
        # Verify game was created successfully
        assert game is not None
        assert game.get_score() == 0
        assert game.is_game_over() is False
        
        # Test that we can access game components
        snake = game._snake
        food = game._food
        collision = game._collision
        
        # Verify component types
        assert isinstance(snake, Snake)
        assert isinstance(food, Food)
        assert isinstance(collision, Collision)
        
        # Test snake properties
        snake_positions = snake.get_positions()
        assert isinstance(snake_positions, list)
        assert len(snake_positions) > 0
        
        # Test food properties
        food_position = food.get_position()
        assert isinstance(food_position, tuple)
        assert len(food_position) == 2
        
        # Test collision properties
        assert hasattr(collision, 'check_boundary_collision')
        assert hasattr(collision, 'check_food_collision')
        assert hasattr(collision, 'check_self_collision')
        
    finally:
        pygame.quit()