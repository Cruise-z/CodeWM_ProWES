"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance
and minimal functionality requirements are met.
"""

import pygame
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game initializes correctly."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create a game instance
    game = Game(screen_width=800, screen_height=600)
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.segment_size == 20
    assert game.running is False
    
    # Verify entities are initialized
    assert game.snake is not None
    assert game.food is not None
    
    # Verify snake initial position
    expected_initial_pos = (400, 300)  # Center of 800x600 screen with 20px segments
    assert game.snake.head == expected_initial_pos
    
    # Verify food position is generated
    assert game.food.position is not None
    
    # Clean up
    pygame.quit()


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create snake at origin
    snake = Snake(initial_position=(0, 0), segment_size=20)
    
    # Test initial state
    assert snake.head == (0, 0)
    assert len(snake.segments) == 1
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    # Verify snake moved right
    assert snake.head == (20, 0)
    
    # Move snake down
    snake.change_direction((0, 1))
    snake.move()
    
    # Verify snake moved down
    assert snake.head == (20, 20)
    
    # Clean up
    pygame.quit()


def test_food_generation():
    """Test food generation functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create food
    food = Food(grid_size=(800, 600), segment_size=20)
    
    # Verify food is initialized
    assert food.grid_size == (800, 600)
    assert food.segment_size == 20
    assert food.position is not None
    
    # Verify food position is within grid bounds
    x, y = food.position
    assert 0 <= x < 800
    assert 0 <= y < 600
    assert x % 20 == 0  # Should align to grid
    assert y % 20 == 0  # Should align to grid
    
    # Clean up
    pygame.quit()


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Test collision checks
    snake_segments = [(40, 40), (20, 40), (0, 40)]
    food_position = (40, 40)
    boundaries = (800, 600)
    
    # Test collision result
    collision_result = Collision.check_collision(
        snake_head=(40, 40),
        snake_segments=snake_segments,
        food_position=food_position,
        boundaries=boundaries
    )
    
    # Verify collision results
    assert collision_result["boundary_collision"] is False
    assert collision_result["self_collision"] is True
    assert collision_result["food_collision"] is True
    
    # Test boundary collision
    boundary_collision_result = Collision.check_collision(
        snake_head=(-10, 40),
        snake_segments=snake_segments,
        food_position=food_position,
        boundaries=boundaries
    )
    
    assert boundary_collision_result["boundary_collision"] is True
    
    # Test no collision
    no_collision_result = Collision.check_collision(
        snake_head=(100, 100),
        snake_segments=snake_segments,
        food_position=food_position,
        boundaries=boundaries
    )
    
    assert no_collision_result["boundary_collision"] is False
    assert no_collision_result["self_collision"] is False
    assert no_collision_result["food_collision"] is False
    
    # Clean up
    pygame.quit()


def test_snake_growth():
    """Test snake growth functionality."""
    # Initialize pygame for testing
    pygame.init()
    
    # Create snake
    snake = Snake(initial_position=(0, 0), segment_size=20)
    
    # Test initial state
    assert len(snake.segments) == 1
    
    # Grow snake
    snake.grow()
    
    # Verify snake grew
    assert len(snake.segments) == 2
    assert snake.segments[-1] == (0, 0)  # Tail should be at initial position
    
    # Move and grow again
    snake.change_direction((1, 0))
    snake.move()
    snake.grow()
    
    # Verify second growth
    assert len(snake.segments) == 3
    assert snake.segments[-1] == (20, 0)  # New tail should be at previous head position
    
    # Clean up
    pygame.quit()