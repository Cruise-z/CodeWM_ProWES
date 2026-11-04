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
    
    # Test initial direction (right)
    initial_segments = snake.segments.copy()
    snake.move()
    assert snake.head == (101, 100)  # Move right by 1 pixel
    
    # Change direction to up
    snake.change_direction((0, -1))
    snake.move()
    assert snake.head == (101, 99)  # Move up by 1 pixel
    
    # Change direction to left
    snake.change_direction((-1, 0))
    snake.move()
    assert snake.head == (100, 99)  # Move left by 1 pixel
    
    # Change direction to down
    snake.change_direction((0, 1))
    snake.move()
    assert snake.head == (100, 100)  # Move down by 1 pixel


def test_snake_growth():
    """Test that Snake grows correctly when instructed."""
    snake = Snake((100, 100))
    
    # Store initial segments
    initial_segments = snake.segments.copy()
    
    # Grow the snake
    snake.grow()
    
    # Check that a new segment was added
    assert len(snake.segments) == len(initial_segments) + 1
    assert snake.segments[-1] == initial_segments[-1]  # Tail should remain at same position


def test_food_generation():
    """Test that Food generates at valid positions."""
    food = Food(800, 600)
    
    # Verify initial position is set
    assert food.position is not None
    
    # Generate new food and verify it's at a valid position
    old_position = food.position
    new_position = food.generate_food()
    
    # Position should be different after regeneration
    assert new_position != old_position
    
    # Position should be within board boundaries (considering 10x10 pixel segments)
    assert 0 <= new_position[0] < 800
    assert 0 <= new_position[1] < 600


def test_collision_detection():
    """Test that Collision detects various collision scenarios."""
    # Create game elements
    snake = Snake((100, 100))
    food = Food(800, 600)
    collision = Collision(800, 600)
    
    # Test food collision (when snake head is at food position)
    food._position = (100, 100)  # Place food where snake head is
    assert collision.check_collision(snake, food) == True
    
    # Test no food collision (when snake head is not at food position)
    food._position = (200, 200)  # Place food elsewhere
    assert collision.check_collision(snake, food) == False
    
    # Test boundary collision (snake head outside boundaries)
    snake_boundary = Snake((-10, 100))  # Head outside left boundary
    assert collision.check_boundary_collision(snake_boundary) == True
    
    # Test no boundary collision (snake head inside boundaries)
    snake_inside = Snake((100, 100))  # Head inside boundaries
    assert collision.check_boundary_collision(snake_inside) == False
    
    # Test self collision (snake head collides with body)
    snake_self = Snake((100, 100))
    snake_self.grow()  # Add a segment
    snake_self.move()  # Move to make head collide with body
    assert collision.check_self_collision(snake_self) == True
    
    # Test no self collision (snake head does not collide with body)
    snake_no_self = Snake((100, 100))
    assert collision.check_self_collision(snake_no_self) == False


def test_game_initialization():
    """Test that Game can be initialized."""
    game = Game(800, 600)
    assert game is not None
    assert game._screen_width == 800
    assert game._screen_height == 600


@patch('pygame.init')
@patch('pygame.display.set_mode')
@patch('pygame.display.set_caption')
@patch('pygame.time.Clock')
def test_game_setup(mock_clock, mock_caption, mock_set_mode, mock_init):
    """Test that Game setup works correctly without actually initializing pygame."""
    # Mock pygame functions to avoid actual initialization
    mock_set_mode.return_value = MagicMock()
    mock_clock.return_value = MagicMock()
    
    game = Game(800, 600)
    
    # Call setup methods
    game._initialize_pygame()
    game._setup_game_elements()
    
    # Verify that components were created
    assert game._snake is not None
    assert game._food is not None
    assert game._collision is not None
    assert game._game_running is False


def test_snake_direction_prevention():
    """Test that Snake prevents 180-degree turns."""
    snake = Snake((100, 100))
    
    # Initial direction is right (1, 0)
    assert snake._direction == (1, 0)
    
    # Try to reverse direction (should not change)
    snake.change_direction((-1, 0))
    assert snake._direction == (1, 0)  # Should remain unchanged
    
    # Change to up direction (should work)
    snake.change_direction((0, -1))
    assert snake._direction == (0, -1)
    
    # Try to reverse again (should not change)
    snake.change_direction((0, 1))
    assert snake._direction == (0, -1)  # Should remain unchanged