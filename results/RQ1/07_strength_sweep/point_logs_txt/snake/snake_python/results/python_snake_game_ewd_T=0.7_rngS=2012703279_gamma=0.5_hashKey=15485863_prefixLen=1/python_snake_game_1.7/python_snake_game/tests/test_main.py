"""
Protocol-level test for the Python Snake Game.

This test verifies the basic runtime wiring and one small core rule
of the snake game implementation, ensuring compliance with the protocol.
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
    assert game.segment_size == 20
    assert game.fps == 10
    assert game.snake is not None
    assert game.food is not None
    assert game.collision is not None
    assert game.running is False


def test_snake_initialization():
    """Test that the Snake class initializes correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    assert snake.segment_size == 20
    assert snake.head == initial_position
    assert snake.direction == (1, 0)  # Starting direction right


def test_food_initialization():
    """Test that the Food class initializes correctly."""
    food = Food(40, 30)  # grid_width=40, grid_height=30
    
    assert food.segment_size == 20
    assert food.grid_width == 40
    assert food.grid_height == 30
    # Position should be generated, but we can't predict exact position
    assert food.position is not None


def test_collision_initialization():
    """Test that the Collision class initializes correctly."""
    collision = Collision(800, 600)
    
    assert collision.screen_width == 800
    assert collision.screen_height == 600
    assert collision.segment_size == 20


def test_snake_movement():
    """Test that the Snake moves correctly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store original head position
    original_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Head should have moved one segment size in current direction (right)
    expected_new_head = (original_head[0] + snake.segment_size, original_head[1])
    assert snake.head == expected_new_head


def test_snake_growth():
    """Test that the Snake grows when instructed."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Store original segments count
    original_segments = len(snake.segments)
    
    # Grow the snake
    snake.grow()
    
    # Segments count should increase by 1
    assert len(snake.segments) == original_segments + 1


def test_snake_direction_change():
    """Test that the Snake changes direction properly."""
    initial_position = (100, 100)
    snake = Snake(initial_position)
    
    # Current direction should be right
    assert snake.direction == (1, 0)
    
    # Change direction to up
    snake.change_direction((0, -1))
    assert snake.direction == (0, -1)
    
    # Try to change to opposite direction (should not change)
    snake.change_direction((0, 1))
    assert snake.direction == (0, -1)  # Should remain up


def test_food_generation():
    """Test that Food generates at valid positions."""
    food = Food(40, 30)
    
    # Position should be within grid bounds and converted to pixel coordinates
    assert 0 <= food.position[0] < 40 * food.segment_size
    assert 0 <= food.position[1] < 30 * food.segment_size


def test_collision_detection():
    """Test collision detection functionality."""
    collision = Collision(800, 600)
    
    # Test snake-food collision (same position)
    snake_head = (100, 100)
    food_position = (100, 100)
    assert collision.check_snake_food_collision(snake_head, food_position) is True
    
    # Test different positions
    food_position = (200, 200)
    assert collision.check_snake_food_collision(snake_head, food_position) is False
    
    # Test wall collision (outside bounds)
    snake_head = (-10, 100)
    assert collision.check_wall_collision(snake_head) is True
    
    # Test inside bounds
    snake_head = (100, 100)
    assert collision.check_wall_collision(snake_head) is False


def test_game_run_method():
    """Test that the game run method returns correct values."""
    game = Game()
    
    # Mock pygame functions to avoid actual window creation
    with patch('pygame.init'), \
         patch('pygame.display.set_mode') as mock_set_mode, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.key.get_pressed') as mock_key_pressed, \
         patch('pygame.display.flip'), \
         patch('pygame.quit'):
        
        # Mock the screen and clock
        mock_screen = MagicMock()
        mock_set_mode.return_value = mock_screen
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Mock event queue to simulate quit event
        mock_event_get.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Mock key press to prevent actual input handling
        mock_key_pressed.return_value = []
        
        # Run the game
        result = game.run_game()
        
        # Should return "quit" when QUIT event occurs
        assert result == "quit"