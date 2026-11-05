"""
Protocol-level test for the Python Snake Game.

This test ensures basic runtime wiring and validates one small core rule
of the game mechanics without relying on the graphical interface.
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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    assert game.score == 0
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._grid_width == 20
    assert game._grid_height == 20


def test_snake_movement():
    """Test basic snake movement functionality."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert snake.head == (5, 5)
    assert len(snake.segments) == 1
    
    # Move right
    snake.change_direction((1, 0))
    snake.move()
    
    assert snake.head == (6, 5)
    assert len(snake.segments) == 1
    
    # Move down
    snake.change_direction((0, 1))
    snake.move()
    
    assert snake.head == (6, 6)
    assert len(snake.segments) == 1


def test_snake_growth():
    """Test that snake grows when instructed."""
    snake = Snake((5, 5))
    
    # Check initial state
    assert len(snake.segments) == 1
    
    # Grow the snake
    snake.grow()
    
    assert len(snake.segments) == 2
    assert snake.segments[1] == (5, 5)  # Tail should be at original head position


def test_food_generation():
    """Test food generation logic."""
    food = Food(10, 10)
    
    # Check initial position is within bounds
    x, y = food.position
    assert 0 <= x < 10
    assert 0 <= y < 10


def test_collision_detection():
    """Test collision detection logic."""
    collision = Collision(10, 10)
    
    # Create a snake at the edge
    snake = Snake((0, 5))
    
    # Check boundary collision
    assert collision.check_boundary_collision(snake) == True
    
    # Create a snake at a valid position
    snake_valid = Snake((5, 5))
    
    # Check no boundary collision
    assert collision.check_boundary_collision(snake_valid) == False
    
    # Check self collision (will be false since snake is only one segment)
    assert collision.check_self_collision(snake_valid) == False


def test_food_collision():
    """Test food collision detection."""
    collision = Collision(10, 10)
    snake = Snake((5, 5))
    food = Food(10, 10)
    
    # Position food at snake head
    food._position = (5, 5)
    
    # Check collision
    assert collision.check_food_collision(snake, food) == True


def test_game_score_tracking():
    """Test that score is properly tracked during gameplay."""
    game = Game()
    
    assert game.score == 0
    
    # Simulate eating food by directly manipulating snake and food
    game._snake.grow()
    game._score += 1
    
    assert game.score == 1


def test_main_function_runtime_wiring():
    """Test that the main function can be called without errors."""
    # Mock pygame to avoid actual graphics initialization
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock'), \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Setup mock events to exit the game loop immediately
        mock_event_get.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        
        # This should not raise any exceptions
        game = Game()
        result = game.run_game()
        
        # Verify the function returns success
        assert result == "success"


def test_game_loop_with_mocked_events():
    """Test game loop behavior with mocked events."""
    # Mock pygame modules
    with patch('pygame.init'), \
         patch('pygame.display.set_mode'), \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_event_get, \
         patch('pygame.quit'):
        
        # Setup mocks
        mock_clock_instance = MagicMock()
        mock_clock.return_value = mock_clock_instance
        
        # Setup mock events to simulate key presses then quit
        mock_event_get.side_effect = [
            [MagicMock(type=pygame.KEYDOWN, key=pygame.K_UP)],
            [MagicMock(type=pygame.QUIT)]
        ]
        
        # Create and run game
        game = Game()
        result = game.run_game()
        
        # Verify successful completion
        assert result == "success"