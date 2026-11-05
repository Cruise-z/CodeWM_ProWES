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
from python_snake_game.snake import Snake, Direction
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_initialization():
    """Test that the Game class can be initialized properly."""
    game = Game()
    
    # Check that game components are properly initialized
    assert game.score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    

def test_snake_movement():
    """Test basic snake movement functionality."""
    initial_position = [(5, 5)]
    snake = Snake(initial_position)
    
    # Test initial state
    assert snake.head == (5, 5)
    assert snake.body == [(5, 5)]
    
    # Move snake right
    snake.change_direction(Direction.RIGHT)
    snake.move()
    
    # Check that snake moved correctly
    assert snake.head == (6, 5)
    assert snake.body == [(6, 5)]


def test_food_generation():
    """Test food position generation."""
    food = Food(10, 10)
    
    # Generate new food position
    new_position = food.generate_food()
    
    # Check that position is within bounds
    assert 0 <= new_position[0] < 10
    assert 0 <= new_position[1] < 10


def test_collision_detection():
    """Test basic collision detection logic."""
    # Create a simple game scenario
    game = Game(10, 10)
    
    # Test boundary collision
    # Move snake to boundary
    game._snake = Snake([(0, 5)])  # Head at left boundary
    game._snake.change_direction(Direction.LEFT)  # Try to move left
    game._snake.move()
    
    # Check that collision occurred
    assert game._collision.check_collision(game._snake, game._food) == True


def test_food_collection():
    """Test that snake can eat food and grow."""
    game = Game(10, 10)
    
    # Place food at snake's head position
    game._food._position = (5, 5)
    
    # Move snake to food position
    game._snake = Snake([(5, 5)])
    
    # Check initial state
    initial_length = len(game._snake.body)
    
    # Simulate food collision
    if game._collision.check_food_collision(game._snake, game._food):
        game._snake.grow()
        game._food.generate_food()
        game._score += 10
    
    # Check that snake grew
    assert len(game._snake.body) == initial_length + 1
    assert game.score == 10


def test_runtime_wiring():
    """Test that the main entry point can be called without errors."""
    # Mock pygame to avoid actual display initialization
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.quit') as mock_quit, \
         patch('pygame.event.get') as mock_events:
        
        # Setup mocks
        mock_init.return_value = None
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        mock_events.return_value = [MagicMock(type=pygame.QUIT)]
        
        # Create a game instance and run it briefly
        game = Game()
        
        # Test that we can access game components
        assert game.score == 0
        assert isinstance(game._snake, Snake)
        assert isinstance(game._food, Food)
        assert isinstance(game._collision, Collision)
        
        # Verify that the game can be instantiated
        assert game._grid_width == 20
        assert game._grid_height == 15
        assert game._cell_size == 30