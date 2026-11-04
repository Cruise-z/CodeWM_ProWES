"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the game implementation, ensuring the protocol compliance.
"""

import pygame
from unittest.mock import patch, MagicMock

# Import the modules we need to test
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class initializes correctly."""
    # Create a game instance with default parameters
    game = Game()
    
    # Verify that game attributes are set correctly
    assert game.screen_size == (800, 600)
    assert game.grid_size == (40, 30)
    assert game.segment_size == 20
    assert game.fps == 10
    
    # Verify that game entities are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_movement():
    """Test basic snake movement functionality."""
    # Create a snake at a known position
    snake = Snake(initial_position=(100, 100), segment_size=20)
    
    # Verify initial state
    assert snake.head == (100, 100)
    assert len(snake.segments) == 1
    
    # Move the snake
    snake.move()
    
    # After moving, head should have moved right (default direction)
    assert snake.head == (120, 100)
    
    # Add a segment by growing
    snake.grow()
    snake.move()
    
    # After growing and moving, snake should have 2 segments
    assert len(snake.segments) == 2


def test_food_generation():
    """Test food generation functionality."""
    # Create food with specific grid size
    food = Food(grid_size=(10, 10), segment_size=20)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food and verify position changes
    old_position = food.position
    food.generate_food()
    new_position = food.position
    
    # Position should change after regeneration
    assert old_position != new_position


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create collision detector
    collision = Collision(screen_size=(800, 600), segment_size=20)
    
    # Create a snake and food for testing
    snake = Snake(initial_position=(100, 100), segment_size=20)
    food = Food(grid_size=(40, 30), segment_size=20)
    
    # Test wall collision (snake at boundary)
    snake_at_boundary = Snake(initial_position=(-10, 100), segment_size=20)
    assert collision.check_wall_collision(snake_at_boundary) is True
    
    # Test no wall collision (snake inside boundary)
    assert collision.check_wall_collision(snake) is False
    
    # Test self collision (snake with no segments)
    empty_snake = Snake(initial_position=(100, 100), segment_size=20)
    assert collision.check_self_collision(empty_snake) is False
    
    # Test food collision (snake at food position)
    food.position = (100, 100)
    assert collision.check_food_collision(snake, food) is True


def test_game_loop_integration():
    """Test basic integration of game components."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.font.Font'):
        
        # Create game instance
        game = Game()
        
        # Verify that the game can be instantiated without errors
        assert game is not None
        
        # Test that game entities are properly linked
        assert game.snake is not None
        assert game.food is not None
        assert game.collision is not None
        
        # Test that snake and food have correct parameters
        assert game.snake.segment_size == game.segment_size
        assert game.food.segment_size == game.segment_size
        assert game.collision.segment_size == game.segment_size


def test_headless_game_functionality():
    """Test core game logic without requiring pygame display."""
    # Create game instance without pygame initialization
    game = Game()
    
    # Test that snake can move and grow
    original_length = len(game.snake.segments)
    game.snake.move()
    assert len(game.snake.segments) == original_length  # No growth yet
    
    game.snake.grow()
    game.snake.move()
    assert len(game.snake.segments) == original_length + 1  # Growth occurred
    
    # Test food generation
    original_pos = game.food.position
    game.food.generate_food()
    assert game.food.position != original_pos
    
    # Test collision detection
    collision = Collision(screen_size=game.screen_size, segment_size=game.segment_size)
    assert collision.check_self_collision(game.snake) is False
    assert collision.check_wall_collision(game.snake) is False