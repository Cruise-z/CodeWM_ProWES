"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pygame

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify game attributes are set correctly
    assert game.screen_width == 800
    assert game.screen_height == 600
    assert game.initial_snake_position == (400, 300)
    
    # Verify game entities are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Verify initial state
    assert snake.head == initial_position
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # Verify the snake moved right (default direction)
    expected_head = (120, 100)  # 20 pixels right due to segment size
    assert snake.head == expected_head


def test_food_generation():
    """Test food generation logic."""
    # Create food and snake for testing
    food = Food()
    snake = Snake((0, 0))
    
    # Generate food
    food.generate_food(800, 600, snake.segments)
    
    # Verify food was generated and is not eaten
    assert not food.is_eaten()
    assert food.position[0] % 20 == 0  # Position should be multiple of segment size
    assert food.position[1] % 20 == 0


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create snake and food
    snake = Snake((100, 100))
    food = Food()
    food.position = (100, 100)  # Place food at snake head
    
    # Test snake-food collision
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert collision_result is True
    
    # Test boundary collision (snake at edge)
    snake_boundary = Snake((0, 0))
    boundary_collision = Collision.check_snake_boundary_collision(snake_boundary, 800, 600)
    assert boundary_collision is False  # Not at boundary yet
    
    # Test self collision (snake with one segment)
    snake_self = Snake((100, 100))
    self_collision = Collision.check_snake_self_collision(snake_self)
    assert self_collision is False  # Single segment can't collide with itself


def test_runtime_wiring():
    """Test that the runtime entry point can be called without errors."""
    # Mock pygame initialization and quit to avoid actual display setup
    with patch('pygame.init') as mock_init, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.key.get_pressed') as mock_keys:
        
        # Setup mocks
        mock_init.return_value = None
        mock_quit.return_value = None
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [pygame.event.Event(pygame.QUIT)]
        mock_keys.return_value = MagicMock()
        
        # Test importing and creating game
        try:
            game = Game()
            # Verify basic functionality works
            assert game is not None
            assert isinstance(game, Game)
        except Exception as e:
            pytest.fail(f"Runtime wiring test failed with exception: {e}")

        # Test that the game can be instantiated and basic methods work
        try:
            # Test snake creation
            snake = Snake((100, 100))
            assert snake is not None
            
            # Test food creation
            food = Food()
            assert food is not None
            
            # Test collision creation
            collision = Collision()
            assert collision is not None
            
        except Exception as e:
            pytest.fail(f"Basic component instantiation failed: {e}")