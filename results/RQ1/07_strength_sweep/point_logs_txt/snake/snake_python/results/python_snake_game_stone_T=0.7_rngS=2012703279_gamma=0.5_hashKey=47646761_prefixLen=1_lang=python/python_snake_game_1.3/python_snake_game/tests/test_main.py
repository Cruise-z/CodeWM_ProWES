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
    """Test that all required modules can be imported successfully."""
    # This test ensures that all modules can be imported without errors
    assert Game is not None
    assert Snake is not None
    assert Food is not None
    assert Collision is not None


def test_snake_initialization():
    """Test that Snake can be initialized with default and custom positions."""
    # Test default initialization
    snake = Snake()
    assert len(snake.segments) == 1
    assert snake.head == (100, 100)
    
    # Test custom initialization
    custom_position = (50, 50)
    snake_custom = Snake(custom_position)
    assert snake_custom.head == custom_position


def test_snake_movement():
    """Test that Snake moves correctly in different directions."""
    snake = Snake((100, 100))
    
    # Test moving right (default direction)
    snake.move()
    assert snake.head == (101, 100)
    
    # Test changing direction to up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (101, 99)
    
    # Test changing direction to left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 99)
    
    # Test changing direction to down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (100, 100)


def test_snake_growth():
    """Test that Snake grows correctly when instructed."""
    snake = Snake((100, 100))
    
    # Initial state
    initial_segments = snake.segments
    assert len(initial_segments) == 1
    
    # Grow the snake
    snake.grow()
    new_segments = snake.segments
    assert len(new_segments) == 2
    assert new_segments[-1] == initial_segments[-1]  # Tail should remain at same position


def test_food_generation():
    """Test that Food generates positions correctly."""
    food = Food(800, 600)
    
    # Test that initial position is set
    assert isinstance(food.position, tuple)
    assert len(food.position) == 2
    
    # Test generating new food position
    old_position = food.position
    new_position = food.generate_food()
    
    # New position should be different from old one
    assert new_position != old_position
    assert isinstance(new_position, tuple)
    assert len(new_position) == 2


def test_collision_detection():
    """Test basic collision detection functionality."""
    # Create test objects
    snake = Snake((100, 100))
    food = Food(800, 600)
    
    # Set food position to match snake head (for collision test)
    food._position = (100, 100)
    
    # Create collision detector
    collision = Collision(800, 600)
    
    # Test collision between snake and food
    assert collision.check_collision(snake, food) == True
    
    # Test no collision when positions don't match
    food._position = (200, 200)
    assert collision.check_collision(snake, food) == False


def test_boundary_collision():
    """Test boundary collision detection."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    
    # Test normal position (should not collide)
    assert collision.check_boundary_collision(snake) == False
    
    # Test position outside boundaries
    snake = Snake((-10, 100))  # Head outside left boundary
    assert collision.check_boundary_collision(snake) == True
    
    snake = Snake((810, 100))  # Head outside right boundary
    assert collision.check_boundary_collision(snake) == True
    
    snake = Snake((100, -10))  # Head outside top boundary
    assert collision.check_boundary_collision(snake) == True
    
    snake = Snake((100, 610))  # Head outside bottom boundary
    assert collision.check_boundary_collision(snake) == True


def test_self_collision():
    """Test self-collision detection."""
    collision = Collision(800, 600)
    snake = Snake((100, 100))
    
    # Normal case - no self collision
    assert collision.check_self_collision(snake) == False
    
    # Create a snake that would collide with itself
    # This is tricky to test directly since we'd need to create a self-intersecting snake
    # But we can at least verify the method exists and returns expected types
    assert isinstance(collision.check_self_collision(snake), bool)


def test_game_initialization():
    """Test that Game can be initialized properly."""
    game = Game(800, 600)
    
    # Verify that game components are properly initialized
    assert game._board_width == 800
    assert game._board_height == 600
    assert isinstance(game._snake, Snake)
    assert isinstance(game._food, Food)
    assert isinstance(game._collision, Collision)
    assert game._score == 0
    assert game._game_running == False


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.time.Clock')
@patch('pygame.event.get')
@patch('pygame.quit')
def test_game_run_method(mock_pygame_quit, mock_pygame_event_get, 
                        mock_pygame_clock, mock_pygame_display, 
                        mock_pygame_init):
    """Test that Game.run_game method executes without errors."""
    # Mock pygame functions to avoid actual graphics calls
    mock_pygame_display.return_value = MagicMock()
    mock_pygame_clock.return_value = MagicMock()
    mock_pygame_event_get.return_value = [
        MagicMock(type=pygame.QUIT)
    ]
    
    # Create game instance
    game = Game(800, 600)
    
    # This should not raise any exceptions
    result = game.run_game()
    
    # Verify the result
    assert result == "Game executed successfully"
    
    # Verify that pygame functions were called
    mock_pygame_init.assert_called_once()
    mock_pygame_quit.assert_called_once()