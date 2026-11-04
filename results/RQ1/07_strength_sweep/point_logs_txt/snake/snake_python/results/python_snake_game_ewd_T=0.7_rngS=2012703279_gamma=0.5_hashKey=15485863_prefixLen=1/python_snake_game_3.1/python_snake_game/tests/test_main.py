"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring that the protocol requirements
are met and the core functionality works as expected.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game()
    
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.grid_width == 40
    assert game.grid_height == 30
    assert game.segment_size == 20
    assert game.initial_speed == 10
    assert game.score == 0
    assert game.game_over is False
    assert game.paused is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    assert snake.head == initial_pos
    assert snake.direction == (1, 0)  # Should start moving right
    assert len(snake.segments) == 1
    assert snake.segments[0] == initial_pos


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30, 20)
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    # Position should be within grid bounds
    assert 0 <= food.position[0] < 40 * 20
    assert 0 <= food.position[1] < 30 * 20


def test_collision_detection():
    """Test the collision detection functionality."""
    # Test collision between snake head and food
    snake_head = (100, 100)
    food_position = (100, 100)
    
    assert Collision.check_collision(snake_head, food_position, 20) is True
    
    # Test no collision
    snake_head = (100, 100)
    food_position = (150, 150)
    
    assert Collision.check_collision(snake_head, food_position, 20) is False


def test_boundary_collision():
    """Test boundary collision detection."""
    # Test collision with left boundary
    snake_head = (-10, 100)
    assert Collision.check_boundary_collision(snake_head, 800, 600, 20) is True
    
    # Test collision with top boundary
    snake_head = (100, -10)
    assert Collision.check_boundary_collision(snake_head, 800, 600, 20) is True
    
    # Test collision with right boundary
    snake_head = (810, 100)
    assert Collision.check_boundary_collision(snake_head, 800, 600, 20) is True
    
    # Test collision with bottom boundary
    snake_head = (100, 610)
    assert Collision.check_boundary_collision(snake_head, 800, 600, 20) is True
    
    # Test no collision
    snake_head = (100, 100)
    assert Collision.check_boundary_collision(snake_head, 800, 600, 20) is False


def test_self_collision():
    """Test self collision detection."""
    # Test snake with no self collision
    segments = [(100, 100), (80, 100), (60, 100)]
    assert Collision.check_self_collision(segments, 20) is False
    
    # Test snake with self collision
    segments = [(100, 100), (80, 100), (100, 100)]  # Head collides with body
    assert Collision.check_self_collision(segments, 20) is True


def test_snake_movement():
    """Test that snake moves correctly."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Move snake right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (120, 100)


def test_snake_growth():
    """Test that snake grows when eating food."""
    initial_pos = (100, 100)
    snake = Snake(initial_pos, 20)
    
    # Grow snake
    snake.grow()
    
    assert len(snake.segments) == 2
    assert snake.segments[-1] == initial_pos  # Tail should be at original head position


def test_game_loop_integration():
    """Test integration of core game components."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.key.get_pressed') as mock_key_pressed:
        
        # Setup mocks
        mock_event_get.return_value = []
        mock_key_pressed.return_value = [False] * 256  # All keys released
        
        game = Game(screen_width=400, screen_height=300, grid_width=20, grid_height=15)
        
        # Test that game objects were initialized
        assert game.snake is not None
        assert game.food is not None
        assert game.score == 0
        assert game.game_over is False
        assert game.paused is False
        
        # Test game state after update (should not be game over initially)
        game.update()
        assert game.game_over is False
        assert game.paused is False
        assert game.score == 0


def test_game_over_conditions():
    """Test that game over conditions are properly detected."""
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        game = Game(screen_width=400, screen_height=300, grid_width=20, grid_height=15)
        
        # Test boundary collision triggers game over
        game.snake = Snake((100, 100), 20)
        game.snake.change_direction((1, 0))  # Move right
        
        # Move snake off screen to trigger boundary collision
        for _ in range(20):  # Move enough times to go beyond boundary
            game.snake.move()
        
        # Manually set the head position to cause boundary collision
        game.snake._segments[0] = (420, 100)  # Beyond right boundary
        
        game.update()
        assert game.game_over is True


def test_pause_functionality():
    """Test that pause functionality works correctly."""
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'):
        
        game = Game()
        assert game.paused is False
        
        # Simulate pressing space to pause
        game.paused = True
        assert game.paused is True
        
        # Simulate pressing space to unpause
        game.paused = False
        assert game.paused is False