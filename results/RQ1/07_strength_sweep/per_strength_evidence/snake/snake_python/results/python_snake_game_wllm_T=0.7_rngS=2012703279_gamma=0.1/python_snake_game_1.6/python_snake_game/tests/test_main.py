"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation.
"""

import sys
from unittest.mock import patch, MagicMock
import pytest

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
    assert game.segment_size == 20
    assert game.grid_width == 40  # 800 / 20
    assert game.grid_height == 30  # 600 / 20
    
    # Verify game objects are created
    assert isinstance(game.snake, Snake)
    assert isinstance(game.food, Food)
    assert isinstance(game.collision, Collision)
    
    # Verify initial game state
    assert game.score == 0
    assert game.game_over is False
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position, 20)
    
    # Verify snake attributes
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert snake.length == 1
    
    # Verify initial direction
    assert snake.direction == (1, 0)  # Right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30, 20)
    
    # Verify food attributes
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    
    # Verify food position is generated
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(40, 30, 20)
    
    # Verify collision attributes
    assert collision.grid_width == 40
    assert collision.grid_height == 30
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial head position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Verify head position changed correctly
    expected_head = (120, 100)  # Moved right by 20 pixels
    assert snake.head == expected_head
    
    # Verify the rest of the segments shifted
    assert len(snake.get_positions()) == 1


def test_snake_growth():
    """Test that the Snake grows correctly."""
    snake = Snake((100, 100), 20)
    
    # Store initial length
    initial_length = snake.length
    
    # Grow the snake
    snake.grow()
    
    # Verify length increased
    assert snake.length == initial_length + 1
    
    # Verify the new segment was added at the tail
    positions = snake.get_positions()
    assert len(positions) == initial_length + 1
    assert positions[-1] == positions[-2]  # Last two segments should be equal


def test_food_generation():
    """Test that Food generates new positions correctly."""
    food = Food(40, 30, 20)
    
    # Store initial position
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    
    # Verify new position was generated
    new_position = food.get_position()
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2
    # Note: We don't strictly verify the exact new position since it's random,
    # but we verify it's a valid tuple of two integers


def test_collision_detection():
    """Test that Collision detects collisions correctly."""
    collision = Collision(40, 30, 20)
    snake = Snake((100, 100), 20)
    
    # Test collision with food
    food_position = (100, 100)
    assert collision.check_collision(snake.head, food_position) is True
    
    # Test no collision with food
    food_position = (120, 100)
    assert collision.check_collision(snake.head, food_position) is False
    
    # Test wall collision (outside bounds)
    wall_position = (-10, 100)
    assert collision.check_wall_collision(wall_position) is True
    
    # Test no wall collision (inside bounds)
    safe_position = (100, 100)
    assert collision.check_wall_collision(safe_position) is False
    
    # Test self collision
    snake_segments = [(100, 100), (80, 100), (60, 100)]
    assert collision.check_self_collision((100, 100), snake_segments) is True
    
    # Test no self collision
    assert collision.check_self_collision((120, 100), snake_segments) is False


def test_game_loop_integration():
    """Test integration of game components in a simple scenario."""
    # Create a game instance
    game = Game(800, 600, 20)
    
    # Mock pygame functions to avoid actual display calls
    with patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.display.flip') as mock_flip, \
         patch('pygame.quit') as mock_quit:
        
        # Mock the screen and clock
        mock_screen = MagicMock()
        mock_set_mode.return_value = mock_screen
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock events to simulate no input and normal operation
        mock_event_get.return_value = []
        
        # Run a few game steps
        game.running = True
        game.handle_input()  # Should not crash with empty events
        game.update()  # Should not crash
        game.render()  # Should not crash
        
        # Verify that the game didn't end prematurely
        assert game.game_over is False
        assert game.running is True
        
        # Verify that the game loop would continue running
        # (This is more of a smoke test than a strict assertion)
        assert game.score == 0  # Score should remain unchanged


def test_game_restart():
    """Test that the game can be restarted correctly."""
    game = Game()
    
    # Modify some game state to make restart meaningful
    game.score = 50
    game.game_over = True
    
    # Store initial snake and food positions
    initial_snake_head = game.snake.head
    initial_food_position = game.food.get_position()
    
    # Restart the game
    game.restart_game()
    
    # Verify game state reset
    assert game.score == 0
    assert game.game_over is False
    
    # Verify snake and food are reinitialized
    assert game.snake.head != initial_snake_head
    assert game.food.get_position() != initial_food_position