"""
Protocol-level test for the Python Snake Game.

This test file verifies the basic runtime wiring and one small core rule
of the snake game implementation. It ensures that the game components
can be imported and work together correctly without requiring a graphical
environment.
"""

import pytest
from unittest.mock import patch, MagicMock
from python_snake_game.game import Game
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


def test_game_imports():
    """Test that all game modules can be imported successfully."""
    # This test ensures that all required modules can be imported
    # without any syntax or import errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default parameters."""
    snake = Snake()
    assert len(snake.get_segments()) == 1
    assert snake.get_position() == (100, 100)


def test_snake_movement():
    """Test that Snake can move in the default direction."""
    snake = Snake()
    initial_position = snake.get_position()
    
    # Move the snake
    snake.move()
    
    # Check that the snake moved one grid unit to the right
    expected_position = (initial_position[0] + 10, initial_position[1])
    assert snake.get_position() == expected_position


def test_snake_growth():
    """Test that Snake can grow when requested."""
    snake = Snake()
    initial_segments = snake.get_segments()
    
    # Grow the snake
    snake.grow()
    
    # Check that the snake has one more segment
    assert len(snake.get_segments()) == len(initial_segments) + 1
    # The new segment should be at the tail position
    assert snake.get_segments()[-1] == initial_segments[-1]


def test_food_initialization():
    """Test that Food can be initialized with default parameters."""
    food = Food(800, 600)
    position = food.get_position()
    
    # Position should be within the screen bounds
    assert 0 <= position[0] < 800
    assert 0 <= position[1] < 600


def test_food_generation():
    """Test that Food can generate new positions."""
    food = Food(800, 600)
    initial_position = food.get_position()
    
    # Generate new food position
    food.generate_food()
    new_position = food.get_position()
    
    # Position should have changed (very unlikely to be the same)
    assert new_position != initial_position


def test_collision_detection():
    """Test that Collision can detect basic collisions."""
    collision = Collision(800, 600)
    
    # Create a snake at the top-left corner
    snake = Snake((0, 0))
    # Create food at the same position
    food = Food(800, 600)
    food._position = (0, 0)
    
    # Check for snake-food collision
    assert collision.check_snake_food_collision(snake, food) is True
    
    # Create a snake at the boundary
    snake_boundary = Snake((800, 600))
    
    # Check for boundary collision
    assert collision.check_snake_boundary_collision(snake_boundary) is True


def test_game_initialization():
    """Test that Game can be initialized with default parameters."""
    game = Game()
    
    assert game._screen_width == 800
    assert game._screen_height == 600
    assert game._grid_size == 10
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)


@patch('pygame.event.get')
@patch('pygame.display.flip')
@patch('pygame.time.Clock.tick')
def test_game_run(mock_clock_tick, mock_flip, mock_event_get):
    """Test that Game can run without errors (headless)."""
    # Mock pygame events to simulate game running briefly
    mock_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Mock pygame display functions to avoid actual rendering
    mock_flip.return_value = None
    mock_clock_tick.return_value = None
    
    # Create and run game
    game = Game()
    
    # This should not raise any exceptions
    result = game.run_game()
    
    assert result == "Game executed successfully"