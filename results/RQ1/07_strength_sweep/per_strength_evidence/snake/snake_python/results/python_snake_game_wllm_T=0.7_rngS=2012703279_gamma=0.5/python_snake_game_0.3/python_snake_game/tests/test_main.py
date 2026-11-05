"""
Protocol-level test for the Python Snake Game.

This test ensures the basic runtime wiring and core game rules work correctly.
It focuses on the integration between the main components without UI dependencies.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    game = Game(screen_width=800, screen_height=600, segment_size=20)
    
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._segment_size == 20
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._game_over == False
    assert game._score == 0


def test_snake_movement():
    """Test that the snake moves correctly."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (120, 100)
    assert len(snake.segments) == 1
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    assert snake.head == (120, 120)
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that the snake grows when instructed."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    assert len(snake.segments) == 2
    assert snake.segments[1] == (100, 100)  # Tail should be at original head position


def test_food_generation():
    """Test that food is generated at valid positions."""
    food = Food(segment_size=20)
    
    # Mock snake segments to avoid actual random generation
    snake_segments = [(40, 40), (60, 40), (60, 60)]
    
    # Generate food
    food.generate_food((800, 600), snake_segments)
    
    # Food should have been generated
    assert food._generated == True
    assert food.position != (0, 0)  # Should not be at default position
    
    # Food should not overlap with snake
    assert food.position not in snake_segments


def test_boundary_collision():
    """Test boundary collision detection."""
    snake = Snake(initial_position=(0, 0), segment_size=20)
    collision = Collision()
    
    # Test boundary collision at left edge
    result = collision.check_boundary_collision(snake, (800, 600))
    assert result == True
    
    # Test no collision at valid position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    result = collision.check_boundary_collision(snake, (800, 600))
    assert result == False


def test_food_collision():
    """Test food collision detection."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(segment_size=20)
    food._position = (100, 100)  # Place food at snake head
    collision = Collision()
    
    # Should detect collision
    result = collision.check_food_collision(snake, food)
    assert result == True
    
    # Move food away
    food._position = (120, 100)
    result = collision.check_food_collision(snake, food)
    assert result == False


def test_self_collision():
    """Test self collision detection."""
    snake = Snake(initial_position=(100, 100), segment_size=20)
    snake.grow()  # Add a segment
    snake.move()  # Move so head is at (120, 100)
    
    # Create a situation where head would collide with body
    # This requires more complex setup, so we'll test the method directly
    collision = Collision()
    
    # Initially no self collision
    result = collision.check_self_collision(snake)
    assert result == False


def test_game_loop_integration():
    """Test basic game loop integration without UI dependencies."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.font.Font'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip'):
        
        # Mock event responses
        mock_event_get.return_value = [
            MagicMock(type=pygame.KEYDOWN, key=pygame.K_RIGHT),
            MagicMock(type=pygame.KEYDOWN, key=pygame.K_UP),
            MagicMock(type=pygame.QUIT)
        ]
        
        game = Game(screen_width=800, screen_height=600, segment_size=20)
        
        # Call update once to process input
        game._update()
        
        # Verify game state changed appropriately
        assert game._game_over == False
        assert game._score == 0  # No food eaten yet
        
        # Test game over condition
        # We'll simulate a boundary collision by placing snake at boundary
        # This requires direct access to internal state for testing purposes
        game._snake = Snake(initial_position=(-20, 100), segment_size=20)
        game._update()
        assert game._game_over == True