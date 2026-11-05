"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It verifies that the game can be initialized and runs without errors,
and that the core collision rule is properly implemented.
"""

import pygame
from unittest.mock import patch
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the game can be initialized without errors."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.initial_speed == 10
    
    # Verify game entities are initialized
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at position (100, 100)
    snake = Snake((100, 100), 20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify snake moved right (default direction)
    assert snake.head == (120, 100)
    
    # Change direction and move again
    snake.change_direction((0, -1))  # Up
    snake.move()
    assert snake.head == (120, 80)


def test_food_generation():
    """Test food generation logic."""
    # Create food in a 40x30 grid with 20px segments
    food = Food(40, 30, 20)
    
    # Verify food position is within bounds
    assert 0 <= food.position[0] < 800  # 40 * 20
    assert 0 <= food.position[1] < 600  # 30 * 20
    
    # Generate new food and verify it's different
    old_position = food.position
    food.generate_food()
    assert food.position != old_position


def test_collision_detection():
    """Test collision detection logic."""
    # Create game components
    snake = Snake((100, 100), 20)
    food = Food(40, 30, 20)
    collision = Collision(40, 30, 20)
    
    # Test snake-food collision when they're at the same position
    food.position = (100, 100)
    assert collision.check_collision(snake, food) is True
    
    # Test snake-food collision when they're at different positions
    food.position = (150, 150)
    assert collision.check_collision(snake, food) is False
    
    # Test wall collision when snake is inside bounds
    snake = Snake((100, 100), 20)
    assert collision.check_wall_collision(snake) is False
    
    # Test wall collision when snake hits left boundary
    snake = Snake((-20, 100), 20)
    assert collision.check_wall_collision(snake) is True
    
    # Test wall collision when snake hits top boundary
    snake = Snake((100, -20), 20)
    assert collision.check_wall_collision(snake) is True
    
    # Test self collision when snake hasn't moved
    snake = Snake((100, 100), 20)
    assert collision.check_self_collision(snake) is False
    
    # Test self collision after growing (should not collide with own body)
    snake.grow()
    assert collision.check_self_collision(snake) is False


def test_game_loop_integration():
    """Test integration of core game components."""
    # Mock pygame to avoid actual initialization
    with patch('pygame.init'), patch('pygame.display.set_mode'), patch('pygame.time.Clock'):
        # Create game
        game = Game()
        
        # Verify game initialization
        assert game.snake is not None
        assert game.food is not None
        assert game.collision is not None
        
        # Test that game can be run without error (mocked)
        # We don't actually run the full game loop here since it would require
        # real pygame window and event handling, but we verify the structure
        
        # Test that snake starts moving right
        assert game.snake.direction == (1, 0)
        
        # Test that food is generated
        assert game.food.position is not None
        
        # Test that collision system is set up
        assert game.collision.grid_width == 40
        assert game.collision.grid_height == 30
        assert game.collision.segment_size == 20


def test_headless_game_functionality():
    """Test core game functionality without GUI dependencies."""
    # Test snake movement without pygame
    snake = Snake((100, 100), 20)
    initial_head = snake.head
    
    # Move snake multiple times
    for _ in range(5):
        snake.move()
    
    # Verify snake moved correctly
    expected_x = initial_head[0] + 5 * 20  # 5 moves right
    assert snake.head[0] == expected_x
    assert snake.head[1] == initial_head[1]
    
    # Test snake growth
    initial_length = len(snake.segments)
    snake.grow()
    assert len(snake.segments) == initial_length + 1
    
    # Test direction changes
    snake.change_direction((0, 1))  # Down
    snake.move()
    assert snake.head[1] == initial_head[1] + 20  # Moved down 20px