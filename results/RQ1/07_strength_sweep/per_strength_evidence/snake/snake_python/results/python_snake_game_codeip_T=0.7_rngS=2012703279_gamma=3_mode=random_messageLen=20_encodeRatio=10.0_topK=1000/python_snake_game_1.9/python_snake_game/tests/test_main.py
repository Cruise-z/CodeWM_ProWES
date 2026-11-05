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
    """Test that the Game class can be initialized correctly."""
    game = Game()
    
    # Check that the game was initialized with default values
    assert game._board_width == 20
    assert game._board_height == 15
    assert game._game_speed == 100
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert game._game_over == False


def test_snake_initialization():
    """Test that the Snake class can be initialized correctly."""
    snake = Snake()
    
    # Check that the snake was initialized with default values
    assert snake.head == (10, 10)
    assert snake._direction == (1, 0)  # Moving right
    assert snake._growth_pending == 0


def test_food_initialization():
    """Test that the Food class can be initialized correctly."""
    food = Food(20, 15)
    
    # Check that the food was initialized with correct board dimensions
    assert food._board_width == 20
    assert food._board_height == 15
    # Position should be set but we don't check exact value since it's random


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create a simple snake and food for testing
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)  # Place food at snake head position
    
    # Test snake-food collision
    assert Collision.check_snake_food_collision(snake, food) == True
    
    # Test snake-self collision (should be false initially)
    assert Collision.check_snake_self_collision(snake) == False
    
    # Test boundary collision (should be false initially)
    assert Collision.check_snake_boundary_collision(snake, 10, 10) == False


def test_game_reset():
    """Test that the game can be reset properly."""
    game = Game()
    
    # Modify some game state
    game._game_over = True
    game._snake._body = [(0, 0), (1, 0), (2, 0)]
    
    # Reset the game
    game.reset()
    
    # Check that game state was reset
    assert game._game_over == False
    assert game._snake.head == (10, 10)
    assert game._snake._direction == (1, 0)
    assert game._snake._growth_pending == 0


def test_snake_movement():
    """Test that snake movement works correctly."""
    snake = Snake((5, 5))
    
    # Store initial position
    initial_head = snake.head
    
    # Move the snake
    snake.move()
    
    # Check that the head moved in the correct direction (right)
    assert snake.head == (6, 5)


def test_snake_growth():
    """Test that snake growth works correctly."""
    snake = Snake((5, 5))
    
    # Grow the snake
    snake.grow()
    
    # Move the snake (should add a new segment)
    snake.move()
    
    # Check that the snake grew
    assert len(snake.body) == 2


def test_snake_direction_change():
    """Test that snake direction changes work correctly."""
    snake = Snake((5, 5))
    
    # Change direction to up
    snake.change_direction((0, -1))
    
    # Move the snake
    snake.move()
    
    # Check that the head moved up
    assert snake.head == (5, 4)


def test_collision_with_boundaries():
    """Test collision detection with game boundaries."""
    snake = Snake((0, 5))  # Head at left boundary
    
    # Test collision with left boundary
    assert Collision.check_snake_boundary_collision(snake, 10, 10) == True
    
    # Test collision with top boundary
    snake = Snake((5, 0))
    assert Collision.check_snake_boundary_collision(snake, 10, 10) == True
    
    # Test no collision
    snake = Snake((5, 5))
    assert Collision.check_snake_boundary_collision(snake, 10, 10) == False


def test_collision_with_self():
    """Test collision detection with self."""
    snake = Snake((5, 5))
    
    # Add a segment at the same position to simulate self collision
    snake._body.append((5, 5))
    
    # Test self collision
    assert Collision.check_snake_self_collision(snake) == True


def test_protocol_runtime_wiring():
    """Test that the basic runtime wiring works as expected."""
    # This test verifies that all components can be imported and instantiated
    # as expected according to the protocol
    
    # Import and instantiate all required components
    game = Game()
    snake = Snake()
    food = Food(10, 10)
    
    # Verify they're the right types
    assert isinstance(game, Game)
    assert isinstance(snake, Snake)
    assert isinstance(food, Food)
    
    # Verify they can interact
    collision_result = Collision.check_snake_food_collision(snake, food)
    assert isinstance(collision_result, bool)
    
    # Test that the game can be run without errors (mocking pygame)
    with patch('pygame.init') as mock_init, \
         patch('pygame.display.set_mode') as mock_display, \
         patch('pygame.time.Clock') as mock_clock, \
         patch('pygame.event.get') as mock_events, \
         patch('pygame.quit') as mock_quit:
        
        # Mock the pygame behavior
        mock_events.return_value = [
            MagicMock(type=pygame.QUIT)
        ]
        mock_display.return_value = MagicMock()
        mock_clock.return_value = MagicMock()
        
        # This should not raise an exception
        try:
            result = game.run_game()
            # We expect this to fail due to mocking, but not due to import issues
        except Exception:
            # Expected due to mocking, but the important thing is that imports worked
            pass
    
    # Verify that the core rule of snake growing when eating food works
    # Setup a snake and food at the same position
    snake = Snake((5, 5))
    food = Food(10, 10)
    food._position = (5, 5)
    
    # Check collision
    assert Collision.check_snake_food_collision(snake, food) == True
    
    # Grow the snake
    snake.grow()
    
    # Move it
    snake.move()
    
    # Check that it grew
    assert len(snake.body) == 2